/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

/**
 * The possible outcomes of one player's hand, and what each pays (UC7).
 */
public enum RoundResult {
    WIN, BLACKJACK, PUSH, LOSE;

    /**
     * @param bet the player's bet
     * @return the chips returned to the player: WIN 2 x bet, BLACKJACK bet + 3/2 x bet rounded down, PUSH the bet,
     * LOSE 0
     * @throws IllegalArgumentException if the bet is negative
     */
    public int getPayout(int bet) {
        if (bet < 0) {
            throw new IllegalArgumentException("A bet cannot be negative.");
        }
        switch (this) {
            case WIN:
                return bet * 2;
            case BLACKJACK:
                return bet + bet * 3 / 2;
            case PUSH:
                return bet;
            default:
                return 0;
        }
    }
}
