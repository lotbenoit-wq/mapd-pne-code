import org.pneditor.petrinet.models.myPetri.Place;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests of {@link Place}.
 *
 * Adapted from the JUnit tutorial (jroyer) to our API:
 * Place(String, int), getToken(), addToken(int), removeToken(int).
 * The tests on arcs, which belonged to Place in the tutorial,
 * are in TestTransition: in our design transitions are the ones that know their arcs.
 */
public class TestPlace {

	private Place p;

	@BeforeEach
	void setUp() {
		// A fresh place for each test: no dependency on the execution order
		p = new Place("P0", 0);
	}

	@Test
	void testConstructor() {
		Place p3 = new Place("P3", 3);
		assertEquals("P3", p3.getName());
		assertEquals(3, p3.getTokens());
	}

	@Test
	void testGetToken() {
		assertEquals(0, p.getTokens());
		assertFalse(p.getTokens() > 0);
	}

	@Test
	void testGetName() {
		assertEquals("P0", p.getName());
	}

	@Test
	void testSetName() {
		p.setName("P1");
		assertEquals("P1", p.getName());
	}

	@Test
	void testToString() {
		assertEquals("Place (P0) : 0", p.toString());
	}

	@Test
	void testAddToken() {
		for (int i = 0; i < 2; i++) {
			p.addToken();
		}
		assertEquals(2, p.getTokens());
		for (int i = 0; i < 3; i++) {
			p.addToken();
		}
		assertEquals(5, p.getTokens());
	}

	@Test
	void testRemoveToken() {
		for (int i = 0; i < 3; i++) {
			p.addToken();
		}
		p.removeToken();
		assertEquals(2, p.getTokens());
		for (int i = 0; i < 2; i++) {
			p.removeToken();
		}
		assertEquals(0, p.getTokens());
	}

	// --- Requirement 7 of the specification: "A place is empty or contains tokens"
	// => the number of tokens is never negative.
	// If an exception is chosen for these cases, use assertThrows(...).

	@Test
	void testConstructorNegativeTokens() {
		assertThrows(IllegalArgumentException.class, () -> new Place("P", -2),
				"Requirement 7: a place cannot be created with a negative number of tokens");
	}
}
