/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayOutputStream;
import org.junit.Before;
import org.junit.Test;

/**
 * Tests for BlackjackPlayer. Requirements R3, R6, R7, R15 and R16 (UC1, UC3, UC5, UC7).
 */
public class BlackjackPlayerTest {

    private BlackjackPlayer player;

    @Before
    public void setUp() {
        player = new BlackjackPlayer("Alice", new Dealer(), TestHelper.scriptedUI(""));
    }

    /**
     * @return a player holding the given ranks, whose dealer deals deckRanks in order and who answers with input
     */
    private BlackjackPlayer playerInTurn(String input, Rank[] handRanks, Rank... deckRanks) {
        Dealer dealer = new Dealer(TestHelper.stackedDeck(deckRanks));
        BlackjackPlayer turnPlayer = new BlackjackPlayer("Bob", dealer, TestHelper.scriptedUI(input));
        TestHelper.giveCards(turnPlayer, handRanks);
        return turnPlayer;
    }

    @Test
    public void testConstructorGoodStartsWith500Chips() {
        assertEquals(500, player.getChips());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorBadBlankName() {
        new BlackjackPlayer("   ", new Dealer(), TestHelper.scriptedUI(""));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorBadNullName() {
        new BlackjackPlayer(null, new Dealer(), TestHelper.scriptedUI(""));
    }

    @Test
    public void testPlaceBetGoodRecordsBet() {
        player.placeBet(100);
        assertEquals(100, player.getBet());
    }

    @Test
    public void testPlaceBetGoodDeductsChips() {
        player.placeBet(100);
        assertEquals(400, player.getChips());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPlaceBetBadZero() {
        player.placeBet(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPlaceBetBadNegative() {
        player.placeBet(-50);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPlaceBetBadMoreThanBalance() {
        player.placeBet(501);
    }

    @Test
    public void testPlaceBetBoundaryMinimumBet() {
        player.placeBet(1);
        assertEquals(499, player.getChips());
    }

    @Test
    public void testPlaceBetBoundaryAllChips() {
        player.placeBet(500);
        assertEquals(0, player.getChips());
    }

    @Test
    public void testReceivePayoutGood() {
        player.receivePayout(200);
        assertEquals(700, player.getChips());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testReceivePayoutBadNegative() {
        player.receivePayout(-1);
    }

    @Test
    public void testReceivePayoutBoundaryZero() {
        player.receivePayout(0);
        assertEquals(500, player.getChips());
    }

    @Test
    public void testClearBetGood() {
        player.placeBet(100);
        player.clearBet();
        assertEquals(0, player.getBet());
    }

    @Test
    public void testPlayGoodStandKeepsHand() {
        BlackjackPlayer turnPlayer = playerInTurn("S\n", new Rank[]{Rank.TEN, Rank.SEVEN}, Rank.FIVE);
        turnPlayer.play();
        assertEquals(2, turnPlayer.getHand().getCardCount());
    }

    @Test
    public void testPlayGoodHitAddsCard() {
        BlackjackPlayer turnPlayer = playerInTurn("H\nS\n", new Rank[]{Rank.TEN, Rank.TWO}, Rank.FIVE);
        turnPlayer.play();
        assertEquals(17, turnPlayer.getHand().getTotal());
    }

    @Test
    public void testPlayGoodBustEndsTurn() {
        // Only one "H" is scripted: asking again after the bust would run out of input and fail
        BlackjackPlayer turnPlayer = playerInTurn("H\n", new Rank[]{Rank.TEN, Rank.SIX}, Rank.KING);
        turnPlayer.play();
        assertTrue(turnPlayer.getHand().isBust());
    }

    @Test
    public void testPlayBoundaryReaching21EndsTurn() {
        BlackjackPlayer turnPlayer = playerInTurn("H\n", new Rank[]{Rank.TEN, Rank.SIX}, Rank.FIVE);
        turnPlayer.play();
        assertEquals(21, turnPlayer.getHand().getTotal());
    }

    @Test
    public void testPlayBoundaryStartingAt21NeverAsks() {
        // No input is scripted, so any question would fail the test
        BlackjackPlayer turnPlayer = playerInTurn("", new Rank[]{Rank.SEVEN, Rank.SEVEN, Rank.SEVEN});
        turnPlayer.play();
        assertEquals(3, turnPlayer.getHand().getCardCount());
    }

    @Test
    public void testPlayBadInvalidChoiceIsRejected() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.FIVE));
        BlackjackPlayer turnPlayer = new BlackjackPlayer("Bob", dealer, TestHelper.scriptedUI("X\nS\n", output));
        TestHelper.giveCards(turnPlayer, Rank.TEN, Rank.SEVEN);
        turnPlayer.play();
        assertTrue(output.toString().contains("Please enter one of"));
    }

    @Test
    public void testPlayGoodHelpShowsRules() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.FIVE));
        BlackjackPlayer turnPlayer = new BlackjackPlayer("Bob", dealer, TestHelper.scriptedUI("?\nS\n", output));
        TestHelper.giveCards(turnPlayer, Rank.TEN, Rank.SEVEN);
        turnPlayer.play();
        assertTrue(output.toString().contains("H = Hit"));
    }
}
