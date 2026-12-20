/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

/**
 * Tests for ConsoleUI input checking and the status display. Requirements R1, R2, R6, R16 and R23 (UC1, UC3, UC5,
 * UC8).
 */
public class ConsoleUITest {

    @Test
    public void testReadIntGood() {
        assertEquals(3, TestHelper.scriptedUI("3\n").readInt("? ", 1, 4));
    }

    @Test
    public void testReadIntBadNotANumberThenValid() {
        assertEquals(2, TestHelper.scriptedUI("abc\n2\n").readInt("? ", 1, 4));
    }

    @Test
    public void testReadIntBadOutOfRangeThenValid() {
        assertEquals(2, TestHelper.scriptedUI("5\n0\n2\n").readInt("? ", 1, 4));
    }

    @Test
    public void testReadIntBadShowsErrorMessage() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        TestHelper.scriptedUI("9\n2\n", output).readInt("? ", 1, 4);
        assertTrue(output.toString().contains("from 1 to 4"));
    }

    @Test
    public void testReadIntBoundaryMinimum() {
        assertEquals(1, TestHelper.scriptedUI("1\n").readInt("? ", 1, 4));
    }

    @Test
    public void testReadIntBoundaryMaximum() {
        assertEquals(4, TestHelper.scriptedUI("4\n").readInt("? ", 1, 4));
    }

    @Test(expected = IllegalStateException.class)
    public void testReadIntBadNoInput() {
        TestHelper.scriptedUI("").readInt("? ", 1, 4);
    }

    @Test
    public void testReadNameGoodTrimsSpaces() {
        assertEquals("Alice", TestHelper.scriptedUI("  Alice  \n").readName("? "));
    }

    @Test
    public void testReadNameBadBlankThenValid() {
        assertEquals("Bob", TestHelper.scriptedUI("\n   \nBob\n").readName("? "));
    }

    @Test
    public void testReadNameBoundarySingleCharacter() {
        assertEquals("Z", TestHelper.scriptedUI("Z\n").readName("? "));
    }

    @Test
    public void testReadChoiceGood() {
        assertEquals('S', TestHelper.scriptedUI("S\n").readChoice("? ", "HS?"));
    }

    @Test
    public void testReadChoiceGoodLowerCaseAccepted() {
        assertEquals('H', TestHelper.scriptedUI("h\n").readChoice("? ", "HS?"));
    }

    @Test
    public void testReadChoiceBadInvalidLetterThenValid() {
        assertEquals('S', TestHelper.scriptedUI("X\nS\n").readChoice("? ", "HS?"));
    }

    @Test
    public void testReadChoiceBoundaryTwoLettersRejected() {
        assertEquals('?', TestHelper.scriptedUI("HS\n?\n").readChoice("? ", "HS?"));
    }

    @Test
    public void testShowGood() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        TestHelper.scriptedUI("", output).show("Hello");
        assertEquals("Hello", output.toString().trim());
    }

    /**
     * @return the status text for one player holding TEN and NINE with a 50 bet, against a dealer showing KING
     * with a face-down FIVE
     */
    private String statusText() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        ConsoleUI ui = TestHelper.scriptedUI("", output);
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.KING, Rank.FIVE));
        dealer.getHand().addCard(dealer.dealCard(true));
        dealer.getHand().addCard(dealer.dealCard(false));
        BlackjackPlayer player = new BlackjackPlayer("Alice", dealer, ui);
        player.placeBet(50);
        TestHelper.giveCards(player, Rank.TEN, Rank.NINE);
        List<BlackjackPlayer> players = new ArrayList<>();
        players.add(player);
        ui.showStatus(players, dealer, 3);
        return output.toString();
    }

    @Test
    public void testShowStatusGoodShowsRound() {
        assertTrue(statusText().contains("Round 3"));
    }

    @Test
    public void testShowStatusGoodShowsPlayerChipsBetAndTotal() {
        assertTrue(statusText().contains("Alice - chips: 450, bet: 50, hand: TEN of SPADES, NINE of SPADES, total: 19"));
    }

    @Test
    public void testShowStatusGoodShowsDealerUpCard() {
        assertTrue(statusText().contains("KING of SPADES"));
    }

    @Test
    public void testShowStatusBadNeverShowsHoleCard() {
        assertFalse(statusText().contains("FIVE"));
    }

    @Test
    public void testShowStatusBoundaryNoPlayers() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        TestHelper.scriptedUI("", output).showStatus(new ArrayList<BlackjackPlayer>(), new Dealer(), 1);
        assertTrue(output.toString().contains("Round 1"));
    }
}
