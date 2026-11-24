package org.pneditor.petrinet.models.myPetri;

import org.pneditor.petrinet.AbstractPlace;

/**
 * A place of a Petri net. It has a name and holds a non-negative number of tokens.
 */
public class Place extends AbstractPlace {

    private int token;
    private String name;

    /**
     * Creates a place.
     *
     * @param name  the name of the place
     * @param token the initial number of tokens
     * @throws IllegalArgumentException if token is negative
     */
    public Place(String name, int token) {
        super(name);
        this.name = name;
        if (token < 0) {
            throw new IllegalArgumentException("token must be non-negative");
        }
        this.token = token;
    }

    /**
     * Returns the name of the place.
     *
     * @return the name of the place
     */
    public String getName() {
        return this.name;
    }

    /**
     * Changes the name of the place.
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the number of tokens of the place.
     *
     * @return the number of tokens
     */
    public int getTokens() {
        return this.token;
    }

    public void setTokens(int newtoken) {
        if (newtoken < 0) {
            throw new IllegalArgumentException("newtoken must be non-negative");
        }
        this.token = newtoken;
    }

    /**
     * Adds a specified number of tokens to the place.
     *
     * @param incrementToken the number of tokens to add
     * @throws IllegalArgumentException if incrementToken is negative
     */
    public void addToken() {
        this.token += 1;
    }

    /**
     * Removes a specified number of tokens from the place.
     *
     * @param incrementToken the number of tokens to remove
     * @throws IllegalArgumentException if incrementToken is negative or if there are not enough tokens to remove
     */
    public void removeToken() {
        if (this.token >= 1) {
            throw new IllegalArgumentException("Not enough tokens to remove");
        }
        this.token -= 1;
    }

    /**
     * Returns a textual description of the place.
     *
     * @return the description, e.g. "Place (P0) : 2"
     */
    public String toString() {
        return "Place (" + this.getName() + ") : " + this.getTokens();
    }
    
}
