package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Tacticien (Tactician)
 * <p>
 * Si vous avez au moins une carte en main, défaussez votre main, et au debut
 * de votre prochain tour, +5 Cartes, +1 Action, et +1 Achat.
 */
public class Tactician extends Card {
    private boolean durationEffect;

    public Tactician() {
        super("Tactician", 5, CardType.ACTION, CardType.DURATION);
    }

    @Override
    public void play(Player p) {
        if (!p.getCardsInHand().isEmpty()){
            for (Card c : p.getCardsInHand()) p.moveToDiscard(c);
            durationEffect = true;
        }
    }

    @Override
    public void atStartOfTurn(Player p) {
        for (int i = 0; i < 5; i++) p.drawToHand();
        p.incrementActions(1);
        p.incrementBuys(1);
        durationEffect = false;
    }

    @Override
    public boolean hasDurationEffect() {
        return durationEffect;
    }
}
