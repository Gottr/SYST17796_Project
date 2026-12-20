/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

/**
 * A human player with a chip balance and a bet for the current round.
 */
public class BlackjackPlayer extends BlackjackParticipant {

    public static final int STARTING_CHIPS = 500;
    public static final int MIN_BET = 1;

    private static final String HELP = "Get closer to 21 than the dealer without going over.\n"
            + "  H = Hit (take another card), S = Stand (end your turn).\n"
            + "  Number cards count their value, J/Q/K count 10, an Ace counts 11 or 1.";

    private int chips;
    private int bet;
    private Dealer dealer;
    private ConsoleUI ui;

    /**
     * @param name the player's name, which cannot be blank
     * @param dealer the dealer who deals this player's cards
     * @param ui the console used for this player's choices
     * @throws IllegalArgumentException if the name is null or blank
     */
    public BlackjackPlayer(String name, Dealer dealer, ConsoleUI ui) {
        super(name);
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("A player's name cannot be blank.");
        }
        this.dealer = dealer;
        this.ui = ui;
        this.chips = STARTING_CHIPS;
    }

    /**
     * Places a bet and removes it from the chip balance (UC3).
     *
     * @param amount the bet, from 1 up to the current balance
     * @throws IllegalArgumentException if the amount is outside 1 to the current balance
     */
    public void placeBet(int amount) {
        if (amount < MIN_BET || amount > chips) {
            throw new IllegalArgumentException("A bet must be from " + MIN_BET + " to " + chips + ".");
        }
        bet = amount;
        chips -= amount;
    }

    /**
     * Adds a payout to the chip balance (UC7).
     *
     * @param amount the chips to add
     * @throws IllegalArgumentException if the amount is negative
     */
    public void receivePayout(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("A payout cannot be negative.");
        }
        chips += amount;
    }

    public int getChips() {
        return chips;
    }

    public int getBet() {
        return bet;
    }

    public void clearBet() {
        bet = 0;
    }

    /**
     * Takes this player's turn: hit or stand until the player stands, busts or reaches 21 (UC5).
     */
    @Override
    public void play() {
        BlackjackHand hand = getHand();
        while (hand.getTotal() < BlackjackHand.BLACKJACK_TOTAL) {
            ui.show(getName() + ", your hand: " + hand + " (total " + hand.getTotal() + ")");
            char choice = ui.readChoice("Hit, Stand or ? for help (H/S/?): ", "HS?");
            if (choice == 'S') {
                return;
            }
            if (choice == '?') {
                ui.show(HELP);
            } else {
                PlayingCard card = dealer.dealCard(true);
                hand.addCard(card);
                ui.show(getName() + " draws " + card + ".");
            }
        }
        if (hand.isBust()) {
            ui.show(getName() + " busts with " + hand.getTotal() + "!");
        } else {
            ui.show(getName() + " has 21!");
        }
    }
}
