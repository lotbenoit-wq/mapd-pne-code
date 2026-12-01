package org.pneditor.petrinet.adapters.myPetri;

import java.util.ListIterator;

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
import org.pneditor.petrinet.models.myPetri.Arc;
import org.pneditor.petrinet.models.myPetri.InArc;


public class PetriNetAdapter extends PetriNetInterface{
    //On appelle les fonctions de notre modèle myPetri
    PetriLattice p = new PetriLattice("petriNet");
    @Override
    public AbstractPlace addPlace() {
        return p.addPlace("place",0); // we can set a static variable to set name to "place n°XX"
    }

    @Override
    public AbstractTransition addTransition() {
        return p.addTransition("transition"); // we can set a static variable to set name to "transition n°XX"
    }

    @Override
    public AbstractArc addRegularArc(AbstractNode source, AbstractNode destination) throws UnimplementedCaseException {
        if (source instanceof Place){
            //On a besoin de ce bloc si on veut changer un arc spécial en arc normal
            //On retire l'arc spécial existant pour ajouter celui-ci
            ListIterator<InArc> iter = ((Transition) destination).getInArcs().listIterator();
            while (iter.hasNext()) {
                Arc arc = iter.next();
                if (arc.getPlace() == source){iter.remove();}; 
            }
            return p.addInArc("inArc", 0, (Place) source, (Transition) destination);
        }
        else if (source instanceof Transition) {
            return p.addOutArc("outArc", 0, (Transition) source, (Place) destination);
        }
        else {
            throw new UnimplementedCaseException("The source is neither a Place neither a Transition");
        }
    }

    @Override
    public AbstractArc addInhibitoryArc(AbstractPlace place, AbstractTransition transition) throws UnimplementedCaseException{
        if (place instanceof Place && transition instanceof AbstractTransition){
            ListIterator<InArc> iter = ((Transition) transition).getInArcs().listIterator();
            while (iter.hasNext()) {
                Arc arc = iter.next();
                if (arc.getPlace() == place){iter.remove();}; 
            }
            return p.addArcZero("ArcEmpty", (Place) place, (Transition) transition);
        }
        else{throw new UnimplementedCaseException("The source is neither a Place neither a Transition");}
    }

    @Override
    public AbstractArc addResetArc(AbstractPlace place, AbstractTransition transition) throws UnimplementedCaseException{
        if (place instanceof Place && transition instanceof AbstractTransition){
            ListIterator<InArc> iter = ((Transition) transition).getInArcs().listIterator();
            while (iter.hasNext()) {
                Arc arc = iter.next();
                if (arc.getPlace() == place){iter.remove();};
            }
            return p.addArcEmpty("ArcZero", (Place) place, (Transition) transition);
        }
        else{throw new UnimplementedCaseException("The source is neither a Place neither a Transition");}
    }

    @Override
    public void removePlace(AbstractPlace place) {
        p.removePlace((Place) place);
    }

    @Override
    public void removeTransition(AbstractTransition transition) {
        p.removeTransition((Transition) transition);
    }

    @Override
    public void removeArc(AbstractArc arc) {
        p.removeArc((Arc) arc);
    }

    @Override
    public boolean isEnabled(AbstractTransition transition) throws ResetArcMultiplicityException {
        Transition t = (Transition) transition;
        return t.isStepable();
    }

    @Override
    public void fire(AbstractTransition transition) throws ResetArcMultiplicityException {
        Transition t = (Transition) transition;
        t.step();
    }
    // Il faut récupérer les fonctions de PetriLatticeInterface et les envoyer à petriiNetInterface
    // Pour que celui ci puisse les utiliser.
}
