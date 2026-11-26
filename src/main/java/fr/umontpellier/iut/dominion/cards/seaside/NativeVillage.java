package fr.umontpellier.iut.dominion.cards.seaside;

import java.util.ArrayList;

import fr.umontpellier.iut.dominion.Button;
import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Village indigène (Native Village)
 * <p>
 * +2 Actions
 * Choisissez : placez la carte du haut de votre pioche, face cachée, sur votre
 * plateau Village indigène (vous pouvez consulter ces cartes à tout moment);
 * ou prenez en main toutes les cartes du plateau.
 */
public class NativeVillage extends Card {
    public NativeVillage() {
        super("Native Village", 2, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        p.incrementActions(2);
        ArrayList<Button> boutons = new ArrayList<>();
        boutons.add(new Button("add", "add"));
        boutons.add(new Button("take", "take"));
        String choice = p.chooseStringFromButtons("Do you want to add on the Native Village mat the card on top of your draw or take in hand all the cards in the mat ?", boutons, false);
        if (choice.equals("add")){
            p.moveToNativeVillageMat(p.getCardFromDeck());
        }
        if (choice.equals("take")){
            for (Card c : p.getCardsOnNativeVillageMat()){
                p.moveToHand(c);
            }
        }
    }
}
