/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

/**
 * The thirteen card ranks, each storing its Blackjack value. An Ace is stored as 11; BlackjackHand counts it as 1
 * when 11 would bust the hand.
 */
public enum Rank {
    TWO(2), THREE(3), FOUR(4), FIVE(5), SIX(6), SEVEN(7), EIGHT(8), NINE(9), TEN(10),
    JACK(10), QUEEN(10), KING(10), ACE(11);

    private final int value;

    Rank(int value) {
        this.value = value;
    }

    /**
     * @return the Blackjack value of this rank
     */
    public int getValue() {
        return value;
    }
}
