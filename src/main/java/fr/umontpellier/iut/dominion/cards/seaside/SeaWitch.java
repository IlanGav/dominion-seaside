package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Sorcière marine (Sea Witch)
 * <p>
 * +2 Cartes
 * Tous vos adversaires reçoivent une Malédiction (Curse).
 * Au début de votre prochain tour, +2 Cartes, puis défaussez 2 cartes.
 */
public class SeaWitch extends Card {
    private boolean durationEffect = false;
    public SeaWitch() {
        super("Sea Witch", 5, CardType.ACTION, CardType.DURATION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        p.drawToHand();
        p.drawToHand();
        durationEffect = true;

        for (Player op : p.getOthersPlayers()) {
            if (!op.hasImmunityEffect()) {
                Card curse = op.getCardFromSupply("Curse");
                if (curse != null) {
                    op.moveToDiscard(curse);
                }
            }
        }
    }

    @Override
    public void atStartOfTurn(Player p) {
        p.drawToHand();
        p.drawToHand();
        durationEffect = false;

        for (int i = 0; i < 2; i++) {
            Card c = p.chooseCardFromHand("Choisir une carte à défausser", false);
            if (c != null) {
                p.moveToDiscard(c);
            }
        }
    }

    @Override
    public boolean hasDurationEffect() {
        return durationEffect;
    }
}
