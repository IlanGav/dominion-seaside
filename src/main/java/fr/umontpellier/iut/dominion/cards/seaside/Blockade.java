package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Blocus (Blockade)
 * <p>
 * Recevez une carte coûtant jusqu'à 4 Pièces, en la mettant de côté.
 * Au début de votre prochain tour, prenez-la en main
 * Tant qu'elle est mise de côté, quand un autre joueur en reçoit un
 * exemplaire durant leur tour, il reçoit une Malédiction (Curse).
 */
public class Blockade extends Card {
    private boolean durationEffect;
    private Card setAsideCard;

    public Blockade() {
        super("Blockade", 4, CardType.ACTION, CardType.DURATION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        setAsideCard = p.chooseCardFromSupply("Choose a card costing up to 4", c -> c.getCost() <= 4, false);
        p.setCardAside(setAsideCard);
        durationEffect = true;
    }

    @Override
    public void atStartOfTurn(Player p) {
        p.moveToHand(setAsideCard);
        durationEffect = false;
    }

    @Override
    public boolean hasDurationEffect() {
        return durationEffect;
    }

    public Card getSetAsideCard() {
        return setAsideCard;
    }
}
