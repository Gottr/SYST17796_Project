/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Shared helpers that build known cards, hands, decks and scripted consoles for the tests.
 */
final class TestHelper {

    private TestHelper() {
    }

    /**
     * @return a face-up card of the given rank (the suit does not matter in Blackjack)
     */
    static PlayingCard card(Rank rank) {
        return new PlayingCard(rank, Suit.SPADES);
    }

    /**
     * @return a hand holding one card of each given rank, in order
     */
    static BlackjackHand hand(Rank... ranks) {
        BlackjackHand hand = new BlackjackHand();
        for (Rank rank : ranks) {
            hand.addCard(card(rank));
        }
        return hand;
    }

    /**
     * Fills a participant's hand with one card of each given rank.
     */
    static void giveCards(BlackjackParticipant participant, Rank... ranks) {
        for (Rank rank : ranks) {
            participant.getHand().addCard(card(rank));
        }
    }

    /**
     * @return a deck that deals the given ranks in order, first rank on top
     */
    static Deck stackedDeck(Rank... ranksTopFirst) {
        List<PlayingCard> cards = new ArrayList<>();
        for (Rank rank : ranksTopFirst) {
            cards.add(card(rank));
        }
        return new Deck(cards);
    }

    /**
     * @return a console that reads the given lines of input and discards its output
     */
    static ConsoleUI scriptedUI(String input) {
        return scriptedUI(input, new ByteArrayOutputStream());
    }

    /**
     * @return a console that reads the given lines of input and writes its output to the given buffer
     */
    static ConsoleUI scriptedUI(String input, ByteArrayOutputStream output) {
        return new ConsoleUI(new Scanner(input), new PrintStream(output, true));
    }
}
