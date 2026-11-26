package fr.umontpellier.iut.dominion.cards.seaside;

import java.util.ArrayList;
import java.util.List;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Vigie (Lookout)
 * <p>
 * +1 Action
 * Consultez les 3 premières cartes des votre pioche. Écartez-en une.
 * Défaussez-en une. Placez la carte restante sur le haut de votre pioche.
 */
public class Lookout extends Card {
    public Lookout() {
        super("Lookout", 3, CardType.ACTION);
    }

    @Override
    public void play(Player p){
        p.incrementActions(1);
        List<Card> cards = new ArrayList<>();
        for (int i = 0; i < 3; i++ ) {
            Card c = p.getCardFromDeck();
            if (c == null) { // Eviter bugs si jamais il y a moins de 3 cards.
                break;
            }
            c.moveTo(cards);
        }

        Card cardTrash = p.chooseCardFromButtons("Trash a card : ", cards, false);
        if (cardTrash != null) {
            p.moveToTrash(cardTrash);
        }

        Card cardDiscard = p.chooseCardFromButtons("Trash a card : ", cards, false);
        if (cardDiscard != null) {
            p.moveToDiscard(cardDiscard);
        }
        
        while (!cards.isEmpty()) {
            p.moveToDraw(cards.getFirst());
        }
    }
}
