package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Entrepôt (Warehouse)
 * <p>
 * +3 Cartes
 * +1 Action
 * Défaussez 3 cartes.
 */
public class Warehouse extends Card {
    public Warehouse() {
        super("Warehouse", 3, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        p.drawToHand();
        p.drawToHand();
        p.drawToHand();
        p.incrementActions(1);
        int n = 3;
        while (n > 0 && !p.getCardsInDraw().isEmpty()){
            Card c = p.chooseCardFromHand("Discard &d card(s).".formatted(n), false);
            p.moveToDiscard(c);
            n -= 1;
        }

    }
}
