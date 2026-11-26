package fr.umontpellier.iut.dominion.cards.seaside;

import java.util.List;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Contrebandiers (Smugglers)
 * <p>
 * Recevez un exemplaire d'une carte coûtant jusqu'à 6 Pièces que le joueur
 * à votre droite a reçues à son dernier tour.
 */
public class Smugglers extends Card {
    public Smugglers() {
        super("Smugglers", 3, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        List<Player> others = p.getOthersPlayers();
        Player playerToRight = others.getFirst();

        List<String> lastGainedNames = playerToRight.getCardsGainedLastTurn();
        
        Card choice = p.chooseCardFromSupply("Choose a card gained by the player to your right", c -> c.getCost() <= 6 && lastGainedNames.contains(c.getName()), true);
        if (choice != null) p.moveToDiscard(choice);
    }
}
