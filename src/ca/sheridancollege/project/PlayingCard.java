/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

/**
 * A standard playing card with a rank and a suit, which can be dealt face up or face down.
 */
public class PlayingCard extends Card {

    private Rank rank;
    private Suit suit;
    private boolean faceUp;

    /**
     * Creates a face-up card.
     *
     * @param rank the card's rank
     * @param suit the card's suit
     * @throws IllegalArgumentException if rank or suit is null
     */
    public PlayingCard(Rank rank, Suit suit) {
        if (rank == null || suit == null) {
            throw new IllegalArgumentException("A card needs both a rank and a suit.");
        }
        this.rank = rank;
        this.suit = suit;
        this.faceUp = true;
    }

    public Rank getRank() {
        return rank;
    }

    public Suit getSuit() {
        return suit;
    }

    /**
     * @return the Blackjack value of this card
     */
    public int getValue() {
        return rank.getValue();
    }

    public boolean isFaceUp() {
        return faceUp;
    }

    public void setFaceUp(boolean faceUp) {
        this.faceUp = faceUp;
    }

    /**
     * @return the card as text, e.g. "KING of HEARTS", or "??" when face down
     */
    @Override
    public String toString() {
        if (!faceUp) {
            return "??";
        }
        return rank + " of " + suit;
    }
}
