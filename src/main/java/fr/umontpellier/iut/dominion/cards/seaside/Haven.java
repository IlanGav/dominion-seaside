package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Havre (Haven)
 * <p>
 * +1 Carte
 * +1 Action
 * Mettez de côté une carte de votre main face cachée (sous cette carte).
 * Au début de votre prochain tour, prenez-la en main.
 */
public class Haven extends Card {
    private boolean durationEffect = false;
    public Haven() {
        super("Haven", 2, CardType.ACTION, CardType.DURATION);
    }

    @Override
    public void play(Player p1) {
        p1.drawToHand();
        p1.incrementActions(1);
        durationEffect = true;
        Card c1 = p1.chooseCardFromHand("Choose a card from your hand", false);
        p1.setCardAside(c1);
        
    }

    @Override
    public void atStartOfTurn(Player p1) {
        for (Card c : p1.getCardsSetAside()){
            p1.moveToHand(c);
        }
        durationEffect = false;
    }
    
    @Override
    public boolean hasDurationEffect(){
        return durationEffect;
    }
}
