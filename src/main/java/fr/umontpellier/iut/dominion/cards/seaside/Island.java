package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Île (Island)
 * <p>
 * 2 VP
 * Placez cette carte et une carte de votre main sur votre plateau Île (Island
 * Mat).
 */
public class Island extends Card {
    public Island() {
        super("Island", 4, CardType.ACTION, CardType.VICTORY);
    }
        
    @Override
    public void play(Player p1) {
        Card c = p1.chooseCardFromHand("Choose a card from your hand", false);
        p1.moveToIslandMat(c);
        p1.moveToIslandMat(this);
    }
}
