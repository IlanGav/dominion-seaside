package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Pirate
 * <p>
 * Au début de votre prochain tour, recevez en main un Trésor coûtant jusqu'à
 * 6 Pièces.
 * Quand un joueur reçoit un Trésor, vous pouvez jouer cette carte depuis votre
 * main.
 */
public class Pirate extends Card {
    private boolean durationEffect;

    public Pirate() {
        super("Pirate", 5, CardType.ACTION, CardType.DURATION, CardType.REACTION);
    }

    @Override
    public void play(Player p) {
        durationEffect = true;
    }

    @Override
    public void atStartOfTurn(Player p) {
        durationEffect = false;
        Card choice = p.chooseCardFromSupply("Choose a treasure card", c -> c.getCost() <= 6 && c.hasType(CardType.TREASURE), false);
        p.moveToHand(choice);
    }

    @Override
    public boolean hasDurationEffect() {
        return durationEffect;
    }
}
