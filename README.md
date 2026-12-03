PNEditor (Petri Net editor)
========

The original PNE can be downloaded from [www.pneditor.org](http://www.pneditor.org/)

This instance is the result of a student project by Joris Thaveau for teaching purpose.

It is a simplified Petri net editor that allows the editing of many PetriNet models.

To use:

1. Run org.pneditor.editor.Main as a Java application
2. Select the model used (the menu scans the org.pneditor.petrinet.adapters folder to build a list of available models and adapters). initial and imta are available. Places and transitions are displayed in different ways.
3. Edit the PetriNet and fire transitions.

You may experiment some unexpected exceptions. Especially if you mix models.

The pedagogical approach consists in:

1. Develop your own PetriNet model in an independent project/environment - with no GUI, just the ''business'' view
2. Pack it as a jar, and let it be visible in the path
3. Develop an Adapter in the org.pneditor.petrinet.adapters folder of PNE to make your model editable

The adapter may be simple or complex depending on the "distance" between your model and the one expected by PNE.

Code license: [GNU GPL v3](http://www.gnu.org/licenses/gpl.html)

Requirements: Java SE 8+

## How to run 

1. Prérequis
- Un JDK (8 ou plus)
- Maven, présent dans le PATH (3.10.2)
- Git

2. Cloner, compiler et tester
git clone https://github.com/lotbenoit-wq/mapd-pne-code.git
cd mapd-pne-code
mvn test -Dtest=AllTests

Une connexion Internet est nécessaire la première fois, pour que Maven télécharge ses dépendances. Les JAR locaux sont déjà versionnés dans lib/.

3. Lancer l'éditeur
Sous Windows :

java -cp "target/classes;lib/*" org.pneditor.editor.Main

Sous Linux ou macOS, remplacez le ; par : :

java -cp "target/classes:lib/*" org.pneditor.editor.Main

Dans un IDE, importez le projet comme projet Maven (via pom.xml), puis exécutez Main.java.


## Adapter Design Pattern

The project uses the Adapter design pattern to decouple the Petri net models from the external components that interact with them.

The adapter layer acts as an intermediary between the root package and the Petri net implementations. It translates incoming requests into operations understood by the corresponding Petri net models. 

The models are located in `org.pneditor.petrinet.models` and the adapter is in `org.pneditor.petrinet.adapters`.


## Description des tests

84 tests JUnit 5, répartis en cinq classes. Ils sont adaptés du tutoriel JUnit fourni par l'enseignant. Chaque test repart d'un état neuf (`@BeforeEach`), donc l'ordre d'exécution n'a pas d'importance.

`AllTests` lance `TestPlace`, `TestTransition`, `TestInArc`, `TestOutArc` et `TestPetriLattice`.

### `TestPlace` (10 tests)

Avant chaque test : une place `P0` vide.

| Test | Ce qui est vérifié |
|---|---|
| `testConstructor` | `new Place("P3", 3)` a le bon nom et 3 jetons |
| `testGetToken` | `P0` contient 0 jeton |
| `testGetName` | `getName()` renvoie `P0` |
| `testSetName` | `setName("P1")` change le nom |
| `testToString` | L'affichage vaut `Place (P0) : 0` |
| `testAddToken` | Ajouts successifs : 0 + 2 = 2, puis 2 + 3 = 5 |
| `testRemoveToken` | Retraits successifs : 3 − 1 = 2, puis 2 − 2 = 0 |
| `testConstructorNegativeTokens` | Créer une place avec −2 jetons lève `IllegalArgumentException` (exigence 7) |
| `testRemoveTokenMoreThanAvailable` | Retirer 2 jetons d'une place qui n'en a qu'un lève `IllegalArgumentException` (exigence 7) |
| `testAddTokenNegative` | `addToken(-3)` lève `IllegalArgumentException` (exigence 7) |

### `TestTransition` (18 tests)

Avant chaque test, le réseau du tutoriel est reconstruit :

```text
P0 (1 jeton) --1--> T0 --2--> P1 (0 jeton) --1--> T1 --2--> P0
```

Les tests d'arcs zéro et videurs ajoutent leur propre place et leur propre transition à ce réseau.

| Test | Ce qui est vérifié |
|---|---|
| `testConstructor` | Une transition neuve a le bon nom et aucun arc |
| `testSetName` | `setName()` change le nom |
| `testAddInArc` | `addInArc` crée un arc entrant de poids 2, relié à la bonne place, rangé dans la transition et dans le réseau |
| `testAddOutArc` | Même chose pour `addOutArc` avec un arc sortant |
| `testAddArcsDirectlyOnTransition` | `Transition.addInArc` et `addOutArc` rangent des arcs créés à la main |
| `testOnlyOneInArcPerPlace` | Un 2e arc P0 → T0 lève `IllegalArgumentException` (exigence 3) |
| `testOnlyOneOutArcPerPlace` | Un 2e arc T0 → P1 lève `IllegalArgumentException` (exigence 3) |
| `testIsStepable` | T0 est tirable (P0 a le jeton demandé), T1 ne l'est pas (P1 est vide) |
| `testStep` | Tirer T0 donne P0 = 0 et P1 = 2 ; ensuite T0 n'est plus tirable et T1 le devient |
| `testStepNotStepableChangesNothing` | Tirer T1, non tirable, ne modifie aucune place |
| `testTwoConsecutiveSteps` | Un 2e tir de T0 est sans effet (P0 = 0, P1 = 2) |
| `testCycle` | Tirer T0 puis T1 donne P0 = 2 et P1 = 1 |
| `testTransitionWithoutInArcIsStepable` | Une transition sans arc entrant, reliée à une place vide, est tirable, ajoute 1 jeton et reste tirable (cas proposé dans le cahier des charges) |
| `testArcZeroEmptyPlaceStepable` | Avec un arc zéro sur une place vide, la transition est tirable |
| `testArcZeroStepDoesNotModifyPlace` | Le tir par un arc zéro ne retire rien de la place source, et l'arc sortant ajoute bien 1 jeton |
| `testArcZeroNonEmptyPlaceNotStepable` | Avec un arc zéro sur une place qui contient un jeton, la transition n'est pas tirable |
| `testArcEmptyEmptiesPlace` | Avec un arc videur sur une place à 3 jetons, la transition est tirable et le tir vide la place |
| `testArcEmptyEmptyPlaceNotStepable` | Avec un arc videur sur une place vide, la transition n'est pas tirable |

### `TestInArc` (22 tests)

Avant chaque test : une place `P0` vide et un arc entrant `A0` de poids 3 relié à `P0`. Les tests d'`ArcEmpty` et d'`ArcZero` créent leur propre arc (`AE0`, `AZ0`) sur cette même place.

| Test | Ce qui est vérifié |
|---|---|
| `testConstructorInArc` | `A0` a le bon nom, le poids 3 et la place `P0` |
| `testConstructorInArcNegativeWeight` | Créer un arc de poids −1 ou 0 lève `IllegalArgumentException` |
| `testGetWeight` | `getWeight()` renvoie 3 |
| `testGetName` | `getName()` renvoie `A0` |
| `testSetName` | `setName("A1")` change le nom |
| `testGetPlace` | `getPlace()` renvoie la place `P0` |
| `testSetPlace` | `setPlace()` relie l'arc à une autre place (`P1`) |
| `testToString` | L'affichage vaut `Incoming arc (A0) : 3` |
| `testSetWeight` | `setWeight(5)` change le poids |
| `testSetWeightNegative` | `setWeight(-1)` lève `IllegalArgumentException` |
| `testIsActive` | Rattaché à une transition, l'arc est inactif quand `P0` est vide et devient actif avec 3 jetons (poids) |
| `testStep` | Tirer l'arc sur une place vide lève `IllegalArgumentException` ; avec 5 jetons, le tir en retire 3 (il en reste 2) |
| `testConstructorArcEmpty` | `AE0` a le bon nom, un poids de 0 et la place `P0` |
| `testIsActiveArcEmpty` | L'arc videur est inactif sur une place vide et actif dès qu'elle contient 1 jeton |
| `testStepArcEmpty` | Tirer l'arc videur sur une place vide lève `IllegalArgumentException` ; avec 5 jetons, le tir vide la place |
| `testSetWeightArcEmpty` | `setWeight(1)` sur un arc videur lève `UnsupportedOperationException` |
| `testToStringArcEmpty` | L'affichage vaut `Emptying arc (AE0)` |
| `testConstructorArcZero` | `AZ0` a le bon nom, un poids de 0 et la place `P0` |
| `testIsActiveArcZero` | L'arc zéro est actif sur une place vide et inactif dès qu'elle contient 1 jeton |
| `testStepArcZero` | Tirer l'arc zéro sur une place vide ne change rien ; avec 5 jetons, le tir lève `IllegalArgumentException` |
| `testSetWeightArcZero` | `setWeight(1)` sur un arc zéro lève `UnsupportedOperationException` |
| `testToStringArcZero` | L'affichage vaut `Zero arc (AZ0)` |

### `TestOutArc` (11 tests)

Avant chaque test : une place `P0` vide et un arc sortant `A0` de poids 3 relié à `P0`.

| Test | Ce qui est vérifié |
|---|---|
| `testConstructorOutArc` | `A0` a le bon nom, le poids 3 et la place `P0` |
| `testConstructorOutArcNegativeWeight` | Créer un arc de poids −1 ou 0 lève `IllegalArgumentException` |
| `testGetWeight` | `getWeight()` renvoie 3 |
| `testGetName` | `getName()` renvoie `A0` |
| `testSetName` | `setName("A1")` change le nom |
| `testGetPlace` | `getPlace()` renvoie la place `P0` |
| `testSetPlace` | `setPlace()` relie l'arc à une autre place (`P1`) |
| `testToString` | L'affichage vaut `Outgoing arc (A0) : 3` |
| `testSetWeight` | `setWeight(5)` change le poids |
| `testSetWeightNegative` | `setWeight(-1)` lève `IllegalArgumentException` |
| `testStep` | Le tir ajoute 3 jetons à `P0` : 0 puis 3, puis 6 au 2e tir |

### `TestPetriLattice` (23 tests)

Avant chaque test : un réseau vide nommé `Petri1`. Les tests d'ajout et de suppression créent leurs propres places, transitions et arcs.

| Test | Ce qui est vérifié |
|---|---|
| `testConstructor` | `new PetriLattice("Petri")` a le bon nom et aucune transition, place ni arc |
| `testGetName` | `getName()` renvoie `Petri1` |
| `testSetName` | `setName("Petri2")` change le nom |
| `testAddPlace` | `addPlace` ajoute une place au réseau |
| `testAddPlaceNegativeWeight` | Créer une place avec −1 jeton lève `IllegalArgumentException` |
| `testGetPlaces` | `getPlaces()` renvoie les deux places ajoutées, dans l'ordre d'ajout |
| `testGetPlacesEmpty` | Un réseau neuf n'a aucune place |
| `testRemovePlace` | Supprimer une place reliée à un arc entrant retire la place et l'arc du réseau |
| `testAddTransition` | `addTransition` ajoute une transition au réseau |
| `testGetTransitions` | `getTransitions()` renvoie les deux transitions ajoutées, dans l'ordre d'ajout |
| `testGetTransitionsEmpty` | Un réseau neuf n'a aucune transition |
| `testRemoveTransition` | Supprimer une transition qui porte un arc entrant retire la transition et l'arc du réseau |
| `testRemoveArc` | `removeArc(arc)` retire l'arc du réseau et de la liste des arcs entrants de sa transition |
| `testGetArcs` | `getArcs()` renvoie l'arc ajouté |
| `testGetArcsEmpty` | Un réseau neuf n'a aucun arc |
| `testAddInArc` | `addInArc` ajoute un arc entrant au réseau |
| `testAddInArcNegativeWeight` | Un arc entrant de poids −1 lève `IllegalArgumentException` |
| `testAddInArcDuplicate` | Un 2e arc entrant entre la même place et la même transition lève `IllegalArgumentException` (exigence 3) |
| `testAddOutArc` | `addOutArc` ajoute un arc sortant au réseau |
| `testAddOutArcNegativeWeight` | Un arc sortant de poids −1 lève `IllegalArgumentException` |
| `testAddOutArcDuplicate` | Un 2e arc sortant entre la même transition et la même place lève `IllegalArgumentException` (exigence 3) |
| `testAddArcEmpty` | `addArcEmpty` ajoute un arc videur au réseau |
| `testAddArcZero` | `addArcZero` ajoute un arc zéro au réseau |
