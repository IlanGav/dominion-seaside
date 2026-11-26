package fr.umontpellier.iut.dominion.cards.seaside;

import java.util.ArrayList;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Vaisseau fantôme (Ghost Ship)
 * <p>
 * +2 Cartes
 * Tous vos adversaires ayant au moins 4 cartes en main placent des cartes
 * de leur main sur leur pioche jusqu'à avoir 3 cartes en main.
 */
public class GhostShip extends Card {
    public GhostShip() {
        super("Ghost Ship", 5, CardType.ACTION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        p.drawToHand();
        p.drawToHand();
        ArrayList<Player> others = p.getOthersPlayers();
        for (Player po : others){
            while (po.getCardsInHand().size() > 3 && !po.hasImmunityEffect()){
                Card c = po.chooseCardFromHand("Choose a card to put into you", false);
                po.moveToDraw(c);
            }
        }
    }
}
