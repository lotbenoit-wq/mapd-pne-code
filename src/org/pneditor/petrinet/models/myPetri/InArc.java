package org.pneditor.petrinet.models.myPetri;

import org.pneditor.petrinet.AbstractNode;
import org.pneditor.petrinet.ResetArcMultiplicityException;

/**
 * Incoming arc: goes from a {@link Place} to a {@link Transition}.
 *
 * It is active when its place holds at least as many tokens as its weight,
 * and it removes that many tokens when the transition is stepped.
 */
public class InArc extends Arc{

    /**
     * Creates an incoming arc.
     *
     * @param name   the name of the arc
     * @param weight the number of tokens required and removed at each step
     * @param place  the source place
     * @throws IllegalArgumentException if weight is negative
     */
    public InArc(String name, int weight, Place place, Transition transition) {
        super(name, weight, place, transition);
    }

    /**
     * Tells whether the arc allows its transition to be stepped.
     *
     * @return true if the place holds at least as many tokens as the weight
     */
    public boolean isActive(){
        return this.getPlace().getTokens() >= this.getWeight();
    }
    
    /**
     * Removes from the place as many tokens as the weight of the arc.
     *
     * @throws IllegalArgumentException if the place holds fewer tokens than the weight
     */
    public void step() {
        if (this.getPlace().getTokens() < this.getWeight()) {
            throw new IllegalArgumentException("Requirement 7: removing more tokens than the place holds must not make it negative");
        }
        for (int i = 1; i <= this.getWeight(); i++){
            this.getPlace().removeToken();
        }
    }
    
    /**
     * Returns a textual description of the arc.
     *
     * @return the description, e.g. "Incoming arc (a1) : 2"
     */
    public String toString() {
        return "Incoming arc (" + this.getName() + ") : " + this.getWeight();
    }

    @Override
    public AbstractNode getSource() {
        return this.getPlace();
    }

    @Override
    public AbstractNode getDestination() {
        return this.getTransition();
    }

    @Override
    public boolean isReset() {
        return false;
    }

    @Override
    public boolean isRegular() {
        return true;
    }

    @Override
    public boolean isInhibitory() {
        return false;
    }

    @Override
    public int getMultiplicity() throws ResetArcMultiplicityException {
        return this.getWeight();
    }

    @Override
    public void setMultiplicity(int multiplicity) throws ResetArcMultiplicityException {
        this.setWeight(multiplicity);
    }
}