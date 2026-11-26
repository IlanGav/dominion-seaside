package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Marée (Tide Pools)
 * <p>
 * +3 Cartes
 * +1 Action
 * Au début de votre prochain tour, défaussez 2 cartes.
 */
public class TidePools extends Card {
    private boolean durationEffect;

    public TidePools() {
        super("Tide Pools", 4, CardType.ACTION, CardType.DURATION);
    }

    @Override
    public void play(Player p) {
        p.drawToHand();
        p.drawToHand();
        p.drawToHand();
        p.incrementActions(1);
        durationEffect = true;
    }

    @Override
    public void atStartOfTurn(Player p) {
        Card c = p.chooseCardFromHand("Discard a card", false);
        p.moveToDiscard(c);
        c = p.chooseCardFromHand("Discard a card", false);
        p.moveToDiscard(c);
        durationEffect = false;
    }

    @Override
    public boolean hasDurationEffect() {
        return durationEffect;
    }
}
