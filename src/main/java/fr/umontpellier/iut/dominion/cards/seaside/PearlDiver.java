package fr.umontpellier.iut.dominion.cards.seaside;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import fr.umontpellier.iut.dominion.Button;
import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Plongeur de perles (Pearl Diver)
 * <p>
 * +1 Carte
 * +1 Action
 * Consultez la carte du bas de votre pioche. Vous pouvez la placer sur le haut.
 */
public class PearlDiver extends Card {
    public PearlDiver() {
        super("Pearl Diver", 2, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        p.drawToHand();
        p.incrementActions(1);
        if (p.getCardsInDraw().isEmpty() && !p.getCardsInDiscard().isEmpty()){
            List<Card> discardShuffled = p.getCardsInDiscard();
            Collections.shuffle(discardShuffled);
            while (!discardShuffled.isEmpty()) p.moveToDraw(discardShuffled.getFirst());
        }
        if (!p.getCardsInDraw().isEmpty()){
            List<Button> boutons = new ArrayList<>();
            boutons.add(new Button("y", "y"));
            boutons.add(new Button("n", "n"));
            String c = p.chooseStringFromButtons("Do you want to put this card on top of your deck ?", boutons, false);
            if (c.equals("y")) p.moveToDraw(p.getCardsInDraw().getFirst());
        }
    }
}
