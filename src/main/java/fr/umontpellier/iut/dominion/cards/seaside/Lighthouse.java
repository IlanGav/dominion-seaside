package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Phare (Lighthouse)
 * <p>
 * +1 Action
 * Maintenant et au début de votre prochain tour, +1 Pièce.
 * D'ici là, les cartes Attaque jouées par vos adversaires ne vous affectent
 * pas.
 */
public class Lighthouse extends Card {
    private boolean durationEffect;

    public Lighthouse() {
        super("Lighthouse", 2, CardType.ACTION, CardType.DURATION);
    }

    @Override
    public void play(Player p) {
        p.incrementMoney(1);
        p.incrementActions(1);
        durationEffect = true;
        p.setImmunityEffect(true);
    }

    @Override
    public void atStartOfTurn(Player p ) {
        p.incrementMoney(1);
        durationEffect = false;
        p.setImmunityEffect(false);
    }

    @Override
    public boolean hasDurationEffect() {
        return durationEffect;
    }
}