package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Avant-poste (Outpost)
 * <p>
 * Piochez seulement 3 cartes pour votre prochaine main.
 * Jouez un tour supplémentaire après celui-ci (mais pas un troisième
 * consécutif).
 */
public class Outpost extends Card {
    private boolean durationEffect = false;

    public Outpost() {
        super("Outpost", 5, CardType.ACTION, CardType.DURATION);
    }

    @Override
    public void play(Player p) {
        durationEffect = true;
        p.setExtraTurn(true);
        p.setNextHandSize(3);
    }

    @Override
    public void atStartOfTurn(Player p) {
        durationEffect = false;
        p.setExtraTurn(false);
        p.setNextHandSize(5);
    }
    
    @Override
    public boolean hasDurationEffect(){
        return durationEffect;
    }

}
