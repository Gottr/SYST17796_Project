/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

import java.util.List;

/**
 * A standard 52-card deck that cards are dealt from.
 */
public class Deck extends GroupOfCards {

    public static final int FULL_DECK_SIZE = 52;

    /**
     * Creates a deck holding all 52 cards, shuffled.
     */
    public Deck() {
        super(FULL_DECK_SIZE);
        reset();
    }

    /**
     * Creates a deck holding the given cards in order, with the first card on top. Used to set up a known deck for
     * testing.
     *
     * @param cardsTopFirst the cards, top card first
     */
    Deck(List<PlayingCard> cardsTopFirst) {
        super(FULL_DECK_SIZE);
        for (int i = cardsTopFirst.size() - 1; i >= 0; i--) {
            addCard(cardsTopFirst.get(i));
        }
    }

    /**
     * Removes and returns the top card of the deck.
     *
     * @return the dealt card
     * @throws IllegalStateException if the deck is empty
     */
    public PlayingCard dealCard() {
        return (PlayingCard) removeTopCard();
    }

    /**
     * @return the number of cards left in the deck
     */
    public int cardsLeft() {
        return getCards().size();
    }

    /**
     * Rebuilds a full 52-card deck and shuffles it.
     */
    public final void reset() {
        clear();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                addCard(new PlayingCard(rank, suit));
            }
        }
        shuffle();
    }
}
