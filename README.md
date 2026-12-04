PNEditor (Petri Net editor)
========

The original PNE can be downloaded from [www.pneditor.org](http://www.pneditor.org/)

This instance is the result of a student project by Joris Thaveau for teaching purpose.

It is a simplified Petri net editor that allows the editing of many PetriNet models.

To use:

1. Run org.pneditor.editor.Main as a Java application
2. Select the model used (the menu scans the org.pneditor.petrinet.adapters folder to build a list of available models and adapters). initial and imta are available. Places and transitions are displayed in different ways.
3. Edit the PetriNet and fire transitions.

You may experience some unexpected exceptions. Especially if you mix models.

The pedagogical approach consists in:

1. Develop your own PetriNet model in an independent project/environment - with no GUI, just the ''business'' view
2. Pack it as a jar, and let it be visible in the path
3. Develop an Adapter in the org.pneditor.petrinet.adapters folder of PNE to make your model editable

The adapter may be simple or complex depending on the "distance" between your model and the one expected by PNE.

Code license: [GNU GPL v3](http://www.gnu.org/licenses/gpl.html)

Requirements: Java SE 8+

## How to run 

### 1. Prerequisites
- A JDK (8 or higher)
- Maven, added to the PATH (3.10.2)
- Git

### 2. Clone, Compile, and Test
```
git clone https://github.com/lotbenoit-wq/mapd-pne-code.git
cd mapd-pne-code
mvn test -Dtest=AllTests
```

### 3. Launch the editor
On Windows:
```
java -cp "target/classes;lib/*" org.pneditor.editor.Main
```

On Linux or macOS, replace ; with : :
```
java -cp "target/classes:lib/*" org.pneditor.editor.Main
```

In an IDE, import the project as a Maven project (via pom.xml), then run Main.java.


## Adapter Design Pattern

The project uses the Adapter design pattern to decouple the Petri net models from the external components that interact with them.

The adapter layer acts as an intermediary between the root package and the Petri net implementations. It translates incoming requests into operations understood by the corresponding Petri net models. 

The models are located in `org.pneditor.petrinet.models` and the adapter is in `org.pneditor.petrinet.adapters`.


## Test description

84 JUnit 5 tests, split into five classes. They are adapted from the provided JUnit tutorial. Each test starts from a fresh state (`@BeforeEach`), so the execution order does not matter.

`AllTests` runs `TestPlace`, `TestTransition`, `TestInArc`, `TestOutArc` and `TestPetriLattice`.

### `TestPlace` (10 tests)

Before each test: an empty place `P0`.

| Test | What is checked |
|---|---|
| `testConstructor` | `new Place("P3", 3)` has the correct name and 3 tokens |
| `testGetToken` | `P0` contains 0 tokens |
| `testGetName` | `getName()` returns `P0` |
| `testSetName` | `setName("P1")` changes the name |
| `testToString` | The output is `Place (P0) : 0` |
| `testAddToken` | Successive additions: 0 + 2 = 2, then 2 + 3 = 5 |
| `testRemoveToken` | Successive removals: 3 − 1 = 2, then 2 − 2 = 0 |
| `testConstructorNegativeTokens` | Creating a place with −2 tokens throws `IllegalArgumentException` (requirement 7) |
| `testRemoveTokenMoreThanAvailable` | Removing 2 tokens from a place that only has one throws `IllegalArgumentException` (requirement 7) |
| `testAddTokenNegative` | `addToken(-3)` throws `IllegalArgumentException` (requirement 7) |

### `TestTransition` (18 tests)

Before each test, the net from the tutorial is rebuilt:

```text
P0 (1 token) --1--> T0 --2--> P1 (0 tokens) --1--> T1 --2--> P0
```

The zero arc and emptying arc tests add their own place and transition to this net.

| Test | What is checked |
|---|---|
| `testConstructor` | A new transition has the correct name and no arcs |
| `testSetName` | `setName()` changes the name |
| `testAddInArc` | `addInArc` creates an incoming arc of weight 2, connected to the correct place, stored in the transition and in the net |
| `testAddOutArc` | Same for `addOutArc` with an outgoing arc |
| `testAddArcsDirectlyOnTransition` | `Transition.addInArc` and `addOutArc` store manually created arcs |
| `testOnlyOneInArcPerPlace` | A 2nd arc P0 → T0 throws `IllegalArgumentException` (requirement 3) |
| `testOnlyOneOutArcPerPlace` | A 2nd arc T0 → P1 throws `IllegalArgumentException` (requirement 3) |
| `testIsStepable` | T0 is fireable (P0 has the required token), T1 is not (P1 is empty) |
| `testStep` | Firing T0 gives P0 = 0 and P1 = 2; then T0 is no longer fireable and T1 becomes fireable |
| `testStepNotStepableChangesNothing` | Firing T1, which is not fireable, does not modify any place |
| `testTwoConsecutiveSteps` | A 2nd firing of T0 has no effect (P0 = 0, P1 = 2) |
| `testCycle` | Firing T0 then T1 gives P0 = 2 and P1 = 1 |
| `testTransitionWithoutInArcIsStepable` | A transition with no incoming arc, connected to an empty place, is fireable, adds 1 token and remains fireable (case suggested in the specifications) |
| `testArcZeroEmptyPlaceStepable` | With a zero arc on an empty place, the transition is fireable |
| `testArcZeroStepDoesNotModifyPlace` | Firing through a zero arc removes nothing from the source place, and the outgoing arc does add 1 token |
| `testArcZeroNonEmptyPlaceNotStepable` | With a zero arc on a place containing a token, the transition is not fireable |
| `testArcEmptyEmptiesPlace` | With an emptying arc on a place with 3 tokens, the transition is fireable and firing empties the place |
| `testArcEmptyEmptyPlaceNotStepable` | With an emptying arc on an empty place, the transition is not fireable |

### `TestInArc` (22 tests)

Before each test: an empty place `P0` and an incoming arc `A0` of weight 3 connected to `P0`. The `ArcEmpty` and `ArcZero` tests create their own arc (`AE0`, `AZ0`) on this same place.

| Test | What is checked |
|---|---|
| `testConstructorInArc` | `A0` has the correct name, weight 3 and place `P0` |
| `testConstructorInArcNegativeWeight` | Creating an arc of weight −1 or 0 throws `IllegalArgumentException` |
| `testGetWeight` | `getWeight()` returns 3 |
| `testGetName` | `getName()` returns `A0` |
| `testSetName` | `setName("A1")` changes the name |
| `testGetPlace` | `getPlace()` returns the place `P0` |
| `testSetPlace` | `setPlace()` connects the arc to another place (`P1`) |
| `testToString` | The output is `Incoming arc (A0) : 3` |
| `testSetWeight` | `setWeight(5)` changes the weight |
| `testSetWeightNegative` | `setWeight(-1)` throws `IllegalArgumentException` |
| `testIsActive` | Attached to a transition, the arc is inactive when `P0` is empty and becomes active with 3 tokens (weight) |
| `testStep` | Firing the arc on an empty place throws `IllegalArgumentException`; with 5 tokens, firing removes 3 (2 remain) |
| `testConstructorArcEmpty` | `AE0` has the correct name, a weight of 0 and place `P0` |
| `testIsActiveArcEmpty` | The emptying arc is inactive on an empty place and active as soon as it contains 1 token |
| `testStepArcEmpty` | Firing the emptying arc on an empty place throws `IllegalArgumentException`; with 5 tokens, firing empties the place |
| `testSetWeightArcEmpty` | `setWeight(1)` on an emptying arc throws `UnsupportedOperationException` |
| `testToStringArcEmpty` | The output is `Emptying arc (AE0)` |
| `testConstructorArcZero` | `AZ0` has the correct name, a weight of 0 and place `P0` |
| `testIsActiveArcZero` | The zero arc is active on an empty place and inactive as soon as it contains 1 token |
| `testStepArcZero` | Firing the zero arc on an empty place changes nothing; with 5 tokens, firing throws `IllegalArgumentException` |
| `testSetWeightArcZero` | `setWeight(1)` on a zero arc throws `UnsupportedOperationException` |
| `testToStringArcZero` | The output is `Zero arc (AZ0)` |

### `TestOutArc` (11 tests)

Before each test: an empty place `P0` and an outgoing arc `A0` of weight 3 connected to `P0`.

| Test | What is checked |
|---|---|
| `testConstructorOutArc` | `A0` has the correct name, weight 3 and place `P0` |
| `testConstructorOutArcNegativeWeight` | Creating an arc of weight −1 or 0 throws `IllegalArgumentException` |
| `testGetWeight` | `getWeight()` returns 3 |
| `testGetName` | `getName()` returns `A0` |
| `testSetName` | `setName("A1")` changes the name |
| `testGetPlace` | `getPlace()` returns the place `P0` |
| `testSetPlace` | `setPlace()` connects the arc to another place (`P1`) |
| `testToString` | The output is `Outgoing arc (A0) : 3` |
| `testSetWeight` | `setWeight(5)` changes the weight |
| `testSetWeightNegative` | `setWeight(-1)` throws `IllegalArgumentException` |
| `testStep` | Firing adds 3 tokens to `P0`: from 0 to 3, then 6 on the 2nd firing |

### `TestPetriLattice` (23 tests)

Before each test: an empty net named `Petri1`. The add and remove tests create their own places, transitions and arcs.

| Test | What is checked |
|---|---|
| `testConstructor` | `new PetriLattice("Petri")` has the correct name and no transitions, places or arcs |
| `testGetName` | `getName()` returns `Petri1` |
| `testSetName` | `setName("Petri2")` changes the name |
| `testAddPlace` | `addPlace` adds a place to the net |
| `testAddPlaceNegativeWeight` | Creating a place with −1 token throws `IllegalArgumentException` |
| `testGetPlaces` | `getPlaces()` returns the two added places, in insertion order |
| `testGetPlacesEmpty` | A new net has no places |
| `testRemovePlace` | Removing a place connected to an incoming arc removes both the place and the arc from the net |
| `testAddTransition` | `addTransition` adds a transition to the net |
| `testGetTransitions` | `getTransitions()` returns the two added transitions, in insertion order |
| `testGetTransitionsEmpty` | A new net has no transitions |
| `testRemoveTransition` | Removing a transition that has an incoming arc removes both the transition and the arc from the net |
| `testRemoveArc` | `removeArc(arc)` removes the arc from the net and from its transition's list of incoming arcs |
| `testGetArcs` | `getArcs()` returns the added arc |
| `testGetArcsEmpty` | A new net has no arcs |
| `testAddInArc` | `addInArc` adds an incoming arc to the net |
| `testAddInArcNegativeWeight` | An incoming arc of weight −1 throws `IllegalArgumentException` |
| `testAddInArcDuplicate` | A 2nd incoming arc between the same place and the same transition throws `IllegalArgumentException` (requirement 3) |
| `testAddOutArc` | `addOutArc` adds an outgoing arc to the net |
| `testAddOutArcNegativeWeight` | An outgoing arc of weight −1 throws `IllegalArgumentException` |
| `testAddOutArcDuplicate` | A 2nd outgoing arc between the same transition and the same place throws `IllegalArgumentException` (requirement 3) |
| `testAddArcEmpty` | `addArcEmpty` adds an emptying arc to the net |
| `testAddArcZero` | `addArcZero` adds a zero arc to the net |
