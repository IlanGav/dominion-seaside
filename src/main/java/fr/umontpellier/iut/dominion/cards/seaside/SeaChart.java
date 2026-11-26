package fr.umontpellier.iut.dominion.cards.seaside;

import java.util.List;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte marine (Sea Chart)
 * <p>
 * +1 Carte
 * +1 Action
 * Dévoilez la carte du haut de votre pioche. Si vous en avez un exemplaire
 * en jeu, prenez-la en main.
 */
public class SeaChart extends Card {
    public SeaChart() {
        super("Sea Chart", 3, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        p.incrementActions(1);
        p.drawToHand();

        Card topCard = p.getCardFromDeck();
        if (topCard != null) {
            p.log("Sea Chart révèle la carte: " + topCard.toLog());

            boolean alreadyInPlay = false;
            List<Card> cardsInPlay = p.getCardsInPlay();
            
            for (Card c : cardsInPlay) {
                // On peu ajouter les logs, mais je ne sais pas comment faire pour la "réveler" dans le jeu XD
                if (c.getName().equals(topCard.getName())) {
                    alreadyInPlay = true;
                    break;
                }
            }
            if (alreadyInPlay) {
                p.moveToHand(topCard);
            }
        }
    }
}
