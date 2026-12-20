/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

/**
 * The cards held by one player or by the dealer, and their Blackjack total.
 */
public class BlackjackHand extends GroupOfCards {

    /** The most cards a hand can hold without going over 21 (4 Aces, 4 Twos and 3 Threes). */
    public static final int MAX_CARDS = 11;
    public static final int BLACKJACK_TOTAL = 21;
    private static final int ACE_ADJUSTMENT = 10;

    public BlackjackHand() {
        super(MAX_CARDS);
    }

    /**
     * @param card the card to add to this hand
     * @throws IllegalArgumentException if the card is null
     */
    public void addCard(PlayingCard card) {
        super.addCard(card);
    }

    /**
     * @return the number of cards in the hand
     */
    public int getCardCount() {
        return getCards().size();
    }

    /**
     * @return the hand's total, counting each Ace as 11 unless that would go over 21
     */
    public int getTotal() {
        int total = 0;
        int aces = 0;
        for (Card card : getCards()) {
            PlayingCard playingCard = (PlayingCard) card;
            total += playingCard.getValue();
            if (playingCard.getRank() == Rank.ACE) {
                aces++;
            }
        }
        while (total > BLACKJACK_TOTAL && aces > 0) {
            total -= ACE_ADJUSTMENT;
            aces--;
        }
        return total;
    }

    /**
     * @return true if the total is over 21
     */
    public boolean isBust() {
        return getTotal() > BLACKJACK_TOTAL;
    }

    /**
     * @return true if the hand is exactly two cards totalling 21
     */
    public boolean isBlackjack() {
        return getCardCount() == 2 && getTotal() == BLACKJACK_TOTAL;
    }

    /**
     * @return the cards in the hand as text, e.g. "ACE of SPADES, KING of HEARTS"
     */
    @Override
    public String toString() {
        StringBuilder text = new StringBuilder();
        for (Card card : getCards()) {
            if (text.length() > 0) {
                text.append(", ");
            }
            text.append(card);
        }
        return text.toString();
    }
}
