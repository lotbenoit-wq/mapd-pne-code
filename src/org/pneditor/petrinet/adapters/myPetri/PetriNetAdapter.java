package org.pneditor.petrinet.adapters.myPetri;

import org.pneditor.petrinet.AbstractArc;
import org.pneditor.petrinet.AbstractNode;
import org.pneditor.petrinet.AbstractPlace;
import org.pneditor.petrinet.AbstractTransition;
import org.pneditor.petrinet.PetriNetInterface;
import org.pneditor.petrinet.ResetArcMultiplicityException;
import org.pneditor.petrinet.UnimplementedCaseException;
import org.pneditor.petrinet.models.myPetri.Place;
import org.pneditor.petrinet.models.myPetri.Transition;
import org.pneditor.petrinet.models.myPetri.PetriLattice;


public class PetriNetAdapter extends PetriNetInterface{
    //On appelle les fonctions de notre modèle myPetri
    PetriLattice p = new PetriLattice("petriNet");
    @Override
    public AbstractPlace addPlace() {
        return p.addPlace("",0);
    }

    @Override
    public AbstractTransition addTransition() {
        return p.addTransition("transition");
    }

    @Override
    public AbstractArc addRegularArc(AbstractNode source, AbstractNode destination) throws UnimplementedCaseException {
        //On a pas de régular arc sur PetriLattice
        
    }

    @Override
    public AbstractArc addInhibitoryArc(AbstractPlace place, AbstractTransition transition){
        return p.addArcZero("arczero", (Place) place, (Transition) transition);
    }

    @Override
    public AbstractArc addResetArc(AbstractPlace place, AbstractTransition transition){
        return p.addArcEmpty("arcempty", (Place) place, (Transition) transition);
    }

    @Override
    public void removePlace(AbstractPlace place) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'removePlace'");
    }

    @Override
    public void removeTransition(AbstractTransition transition) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'removeTransition'");
    }

    @Override
    public void removeArc(AbstractArc arc) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'removeArc'");
    }

    @Override
    public boolean isEnabled(AbstractTransition transition) throws ResetArcMultiplicityException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isEnabled'");
    }

    @Override
    public void fire(AbstractTransition transition) throws ResetArcMultiplicityException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'fire'");
    }
    // Il faut récupérer les fonctions de PetriLatticeInterface et les envoyer à petriiNetInterface
    // Pour que celui ci puisse les utiliser.
}
