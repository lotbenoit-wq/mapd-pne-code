package org.pneditor.petrinet.models.myPetri;

import org.pneditor.petrinet.AbstractNode;
import org.pneditor.petrinet.ResetArcMultiplicityException;

/**
 * Outgoing arc: goes from a {@link Transition} to a {@link Place}.
 *
 * When the transition is stepped, it adds as many tokens to its place as its weight.
 */
public class OutArc extends Arc {

    /**
     * Creates an outgoing arc.
     *
     * @param name   the name of the arc
     * @param weight the number of tokens added at each step
     * @param place  the destination place
     * @throws IllegalArgumentException if weight is negative
     */
    public OutArc(String name, int weight, Place place, Transition transition) {
        super(name, weight, place, transition);
    }
    
    /**
     * Adds to the place as many tokens as the weight of the arc.
     */
    public void step() {
        for (int i = 1; i <= this.getWeight(); i++) {
            this.getPlace().addToken();
        }
    }

    /**
     * Returns a textual description of the arc.
     *
     * @return the description, e.g. "Outgoing arc (a2) : 3"
     */
    public String toString() {
        return "Outgoing arc (" + this.getName() + ") : " + this.getWeight();
    }

    @Override
    public AbstractNode getSource() {
        return this.getTransition();
    }

    @Override
    public AbstractNode getDestination() {
        return this.getPlace();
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
