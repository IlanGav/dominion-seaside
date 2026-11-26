package fr.umontpellier.iut.dominion.cards.seaside;

import java.util.ArrayList;
import java.util.List;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Coupeur de bourse (Cutpurse)
 * <p>
 * +2 Pièces
 * Tous vos adversaires défaussent un Cuivre (Copper) (ou dévoilent une main
 * sans Cuivre).
 */
public class Cutpurse extends Card {
    public Cutpurse() {
        super("Cutpurse", 4, CardType.ACTION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        p.incrementMoney(2);
        ArrayList<Player> other = p.getOthersPlayers();
        for (Player p1 : other) {
            List<Card> handP = p1.getCardsInHand();
            if (!p1.hasImmunityEffect()) {
                for (Card c1 : handP) {
                    if (c1.hasName("Copper")){
                        p1.moveToDiscard(c1);
                        break;
                    }
                }
            }
        }
    }
}
