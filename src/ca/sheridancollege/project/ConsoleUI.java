/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;

/**
 * All keyboard input and screen output for the game. No other class reads input or prints.
 */
public class ConsoleUI {

    private Scanner scanner;
    private PrintStream out;

    public ConsoleUI() {
        this(new Scanner(System.in), System.out);
    }

    /**
     * Creates a console that reads from the given scanner and prints to the given stream. Used to script input and
     * capture output in tests.
     *
     * @param scanner where input is read from
     * @param out where output is printed
     */
    ConsoleUI(Scanner scanner, PrintStream out) {
        this.scanner = scanner;
        this.out = out;
    }

    /**
     * Asks until the user enters a whole number from min to max.
     *
     * @throws IllegalStateException if the input runs out
     */
    public int readInt(String prompt, int min, int max) {
        while (true) {
            String line = readLine(prompt);
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // fall through to the error message
            }
            show("Please enter a whole number from " + min + " to " + max + ".");
        }
    }

    /**
     * Asks until the user enters a non-blank name.
     *
     * @return the name with surrounding spaces removed
     * @throws IllegalStateException if the input runs out
     */
    public String readName(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (!line.isEmpty()) {
                return line;
            }
            show("A name cannot be blank.");
        }
    }

    /**
     * Asks until the user enters one of the characters in options, e.g. "HS?". Letters are not case sensitive.
     *
     * @return the chosen option, in upper case
     * @throws IllegalStateException if the input runs out
     */
    public char readChoice(String prompt, String options) {
        String allowed = options.toUpperCase();
        while (true) {
            String line = readLine(prompt).toUpperCase();
            if (line.length() == 1 && allowed.indexOf(line.charAt(0)) >= 0) {
                return line.charAt(0);
            }
            show("Please enter one of: " + options);
        }
    }

    public void show(String message) {
        out.println(message);
    }

    /**
     * Shows the round number, the dealer's face-up card, and every player's chips, bet and total (UC8).
     */
    public void showStatus(List<BlackjackPlayer> players, Dealer dealer, int round) {
        show("===== Round " + round + " =====");
        PlayingCard upCard = dealer.getUpCard();
        show("Dealer shows: " + dealer.getHand() + (upCard == null ? "" : " (showing " + upCard.getValue() + ")"));
        for (BlackjackPlayer player : players) {
            BlackjackHand hand = player.getHand();
            show(player.getName() + " - chips: " + player.getChips() + ", bet: " + player.getBet()
                    + ", hand: " + hand + ", total: " + hand.getTotal());
        }
    }

    private String readLine(String prompt) {
        out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("No more input.");
        }
        return scanner.nextLine().trim();
    }
}
