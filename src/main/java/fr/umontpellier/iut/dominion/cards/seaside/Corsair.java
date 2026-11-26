package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Corsaire (Corsair)
 * <p>
 * +2 Pièces
 * Au début de votre prochain tour, +1 Carte. D'ici là, chacun de vos
 * adversaires écarte le premier Argent ou Or qu'il joue à chaque tour.
 */
public class Corsair extends Card {
    private boolean durationEffect = false;
    public Corsair() {
        super("Corsair", 5, CardType.ACTION, CardType.DURATION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        p.incrementMoney(2);
        durationEffect = true;
        p.getGame().setCorsairEffect(true);
    }

    @Override
    public void atStartOfTurn(Player p) {
        durationEffect = false;
        p.drawToHand();
        p.getGame().setCorsairEffect(false);
    }

    @Override
    public boolean hasDurationEffect(){
        return durationEffect;
    }
}
