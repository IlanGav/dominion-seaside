package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Navigatrice (Sailor)
 * <p>
 * +1 Action
 * Une fois durant ce tour, quand vous recevez une carte Durée (Duration),
 * vous pouvez la jouer.
 * Au début de votre prochain tour, +2 Pièces et vous pouvez écarter une carte
 * de votre main.
 */
public class Sailor extends Card {
    private boolean durationEffect;

    public Sailor() {
        super("Sailor", 4, CardType.ACTION, CardType.DURATION);
    }

    @Override
    public void play(Player p) {
        durationEffect = true;
        p.incrementSailorIsActive(1);
        p.incrementActions(1);
    }

    @Override
    public void atStartOfTurn(Player p) {
        durationEffect = false;
        p.incrementMoney(2);
        Card choice = p.chooseCardFromHand("Choose a Card to trash", true);
        if (choice != null) p.moveToTrash(choice);
    }

    @Override
    public boolean hasDurationEffect() {
        return durationEffect;
    }
}
