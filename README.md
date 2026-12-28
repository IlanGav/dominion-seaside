# Dominion: Seaside, in Java

> Part of my portfolio: [ilangav.github.io](https://ilangav.github.io/projects/dominion.html)

![A game in progress: the supply of Seaside cards, a player playing Smugglers, and the game log](docs/screenshot.jpg)

An implementation of the rules of the deck-building card game *Dominion* with its *Seaside* expansion, written in Java during my second semester at IUT Montpellier-Sète (SAÉ S2.01, *Object-oriented development*, March–April 2026).

The skeleton (class outlines, test suite, websocket bridge to a browser interface) was provided by the teaching team; the game logic is ours. *Dominion* is a game by Donald X. Vaccarino published by Rio Grande Games; this is a non-commercial student exercise. The card artwork visible in the screenshot belongs to Rio Grande Games; no card images are included in the code.

## What it does

- Full turn structure: action phase, buy phase, clean-up, end-of-game detection and scoring.
- 7 base cards (treasures, victory cards, curse) and 35 *Seaside* kingdom cards with their effects: duration cards that act on the next turn (*Caravan*, *Fishing Village*, *Lighthouse*...), attacks and their defences (*Sea Hag*, *Cutpurse*, *Corsair* against *Lighthouse*), cards that let players choose (*Lookout*, *Salvager*, *Warehouse*...).
- Every player interaction goes through one `choose(...)` method, so the same game runs in the terminal or behind a graphical interface.

## Design

```
Game ─── has ──> Player (2–4)
  │                 ├── draw pile, hand, discard pile, cards in play, duration cards
  │                 └── choose(...)  ← every decision a player makes
  └── has ──> SupplyPile ── of ──> Card (abstract)
                                     ├── cards.common   (Copper, Silver, Gold, Estate, ...)
                                     └── cards.seaside  (Bazaar, Blockade, Sailor, TreasureMap, ...)
```

Each card is a subclass of `Card` that overrides `play(Player)` and, for duration cards, the hook called at the start of the next turn. The class diagram given with the brief is in [`docs/`](docs/diagramme_classes_squelette.png).

## Build and test

Requires JDK 21 and Maven.

```sh
mvn test
```

**Status:** 73 of the 85 tests of the provided suite pass (all game and player tests, 50 of 62 card tests). The cards that are still incomplete are *Ambassador*, *Embargo*, *Navigator*, *Pirate Ship* and *Treasury*, plus the *Corsair* attack when the target has a *Lighthouse* in play.

To play in the terminal, run `fr.umontpellier.iut.dominion.AppDominion` from your IDE.

## My contribution

Team of two students. I wrote most of the `Player` class (drawing, playing and discarding cards, the turn sequence) and part of `Game`, then implemented or fixed about twenty *Seaside* cards, including *Blockade*, *Sailor*, *Treasure Map*, *Smugglers*, *Tide Pools*, *Tactician*, *Sea Hag* and *Pirate*.

## What I learned

- Modelling a rule-heavy domain with inheritance and polymorphism instead of long `if` chains.
- Test-driven work: the suite was our specification, and reading a failing test was the fastest way to understand a rule.
- Splitting work in a shared Git repository without stepping on each other's code.
