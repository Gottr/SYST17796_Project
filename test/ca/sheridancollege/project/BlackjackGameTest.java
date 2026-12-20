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
 * Tests for BlackjackGame: registration, results, settlement, removing players and the winner. Requirements R1–R5
 * and R19–R26 (UC1, UC2, UC7, UC9).
 */
public class BlackjackGameTest {

    private Dealer dealer;
    private BlackjackGame game;

    @Before
    public void setUp() {
        dealer = new Dealer();
        game = new BlackjackGame(TestHelper.scriptedUI(""), dealer);
    }

    /**
     * Adds a player holding playerRanks to the game, gives the dealer dealerRanks, and returns the player's result.
     */
    private RoundResult resultOf(Rank[] playerRanks, Rank... dealerRanks) {
        BlackjackPlayer player = game.addPlayer("Alice");
        TestHelper.giveCards(player, playerRanks);
        TestHelper.giveCards(dealer, dealerRanks);
        return game.determineResult(player);
    }

    // ----- addPlayer (UC1) -----

    @Test
    public void testAddPlayerGood() {
        game.addPlayer("Alice");
        assertEquals(1, game.getPlayers().size());
    }

    @Test
    public void testAddPlayerGoodStartsWith500Chips() {
        assertEquals(500, game.addPlayer("Alice").getChips());
    }

    @Test
    public void testAddPlayerBoundaryFourPlayers() {
        game.addPlayer("A");
        game.addPlayer("B");
        game.addPlayer("C");
        game.addPlayer("D");
        assertEquals(4, game.getPlayers().size());
    }

    @Test(expected = IllegalStateException.class)
    public void testAddPlayerBadFifthPlayer() {
        game.addPlayer("A");
        game.addPlayer("B");
        game.addPlayer("C");
        game.addPlayer("D");
        game.addPlayer("E");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddPlayerBadDuplicateName() {
        game.addPlayer("Alice");
        game.addPlayer("alice");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddPlayerBadBlankName() {
        game.addPlayer("  ");
    }

    // ----- registerPlayers (UC1) -----

    @Test
    public void testRegisterPlayersGood() {
        BlackjackGame scripted = new BlackjackGame(TestHelper.scriptedUI("2\nAlice\nBob\n"), new Dealer());
        scripted.registerPlayers();
        assertEquals(2, scripted.getPlayers().size());
    }

    @Test
    public void testRegisterPlayersBadCountAndDuplicateNameAskedAgain() {
        BlackjackGame scripted = new BlackjackGame(TestHelper.scriptedUI("0\n5\n2\nAlice\nALICE\nBob\n"),
                new Dealer());
        scripted.registerPlayers();
        assertEquals("Bob", scripted.getPlayers().get(1).getName());
    }

    @Test
    public void testRegisterPlayersBoundaryOnePlayer() {
        BlackjackGame scripted = new BlackjackGame(TestHelper.scriptedUI("1\nAlice\n"), new Dealer());
        scripted.registerPlayers();
        assertEquals(1, scripted.getPlayers().size());
    }

    // ----- determineResult (UC7) -----

    @Test
    public void testDetermineResultGoodHigherTotalWins() {
        assertEquals(RoundResult.WIN, resultOf(new Rank[]{Rank.KING, Rank.NINE}, Rank.KING, Rank.EIGHT));
    }

    @Test
    public void testDetermineResultGoodLowerTotalLoses() {
        assertEquals(RoundResult.LOSE, resultOf(new Rank[]{Rank.KING, Rank.SEVEN}, Rank.KING, Rank.EIGHT));
    }

    @Test
    public void testDetermineResultGoodDealerBustPlayerWins() {
        assertEquals(RoundResult.WIN, resultOf(new Rank[]{Rank.TEN, Rank.TWO}, Rank.KING, Rank.SIX, Rank.NINE));
    }

    @Test
    public void testDetermineResultGoodPlayerBlackjack() {
        assertEquals(RoundResult.BLACKJACK, resultOf(new Rank[]{Rank.ACE, Rank.KING}, Rank.KING, Rank.NINE));
    }

    @Test
    public void testDetermineResultBadPlayerBustLosesEvenIfDealerBusts() {
        assertEquals(RoundResult.LOSE,
                resultOf(new Rank[]{Rank.KING, Rank.QUEEN, Rank.FIVE}, Rank.KING, Rank.SIX, Rank.NINE));
    }

    @Test
    public void testDetermineResultBadDealerBlackjackBeatsPlayer21() {
        assertEquals(RoundResult.LOSE,
                resultOf(new Rank[]{Rank.SEVEN, Rank.SEVEN, Rank.SEVEN}, Rank.ACE, Rank.QUEEN));
    }

    @Test
    public void testDetermineResultBoundaryEqualTotalsPush() {
        assertEquals(RoundResult.PUSH, resultOf(new Rank[]{Rank.KING, Rank.EIGHT}, Rank.QUEEN, Rank.EIGHT));
    }

    @Test
    public void testDetermineResultBoundaryBothBlackjackPush() {
        assertEquals(RoundResult.PUSH, resultOf(new Rank[]{Rank.ACE, Rank.KING}, Rank.ACE, Rank.QUEEN));
    }

    @Test
    public void testDetermineResultBoundaryBlackjackBeatsThreeCard21() {
        assertEquals(RoundResult.BLACKJACK,
                resultOf(new Rank[]{Rank.ACE, Rank.KING}, Rank.SEVEN, Rank.SEVEN, Rank.SEVEN));
    }

    // ----- settleRound (UC7) -----

    @Test
    public void testSettleRoundGoodWinnerIsPaid() {
        BlackjackPlayer player = game.addPlayer("Alice");
        player.placeBet(100);
        TestHelper.giveCards(player, Rank.KING, Rank.NINE);
        TestHelper.giveCards(dealer, Rank.KING, Rank.EIGHT);
        game.settleRound();
        assertEquals(600, player.getChips());
    }

    @Test
    public void testSettleRoundGoodClearsBet() {
        BlackjackPlayer player = game.addPlayer("Alice");
        player.placeBet(100);
        TestHelper.giveCards(player, Rank.KING, Rank.NINE);
        TestHelper.giveCards(dealer, Rank.KING, Rank.EIGHT);
        game.settleRound();
        assertEquals(0, player.getBet());
    }

    @Test
    public void testSettleRoundBadLoserIsNotPaid() {
        BlackjackPlayer player = game.addPlayer("Alice");
        player.placeBet(100);
        TestHelper.giveCards(player, Rank.KING, Rank.SEVEN);
        TestHelper.giveCards(dealer, Rank.KING, Rank.EIGHT);
        game.settleRound();
        assertEquals(400, player.getChips());
    }

    @Test
    public void testSettleRoundBoundaryPushReturnsBet() {
        BlackjackPlayer player = game.addPlayer("Alice");
        player.placeBet(100);
        TestHelper.giveCards(player, Rank.KING, Rank.EIGHT);
        TestHelper.giveCards(dealer, Rank.QUEEN, Rank.EIGHT);
        game.settleRound();
        assertEquals(500, player.getChips());
    }

    // ----- removeBrokePlayers (UC2) -----

    @Test
    public void testRemoveBrokePlayersGood() {
        game.addPlayer("Alice").placeBet(500);
        game.removeBrokePlayers();
        assertTrue(game.getPlayers().isEmpty());
    }

    @Test
    public void testRemoveBrokePlayersBadPlayerWithChipsStays() {
        game.addPlayer("Alice").placeBet(100);
        game.removeBrokePlayers();
        assertEquals(1, game.getPlayers().size());
    }

    @Test
    public void testRemoveBrokePlayersBoundaryOneChipStays() {
        game.addPlayer("Alice").placeBet(499);
        game.removeBrokePlayers();
        assertEquals(1, game.getPlayers().size());
    }

    // ----- getWinners / declareWinner (UC9) -----

    @Test
    public void testGetWinnersGoodMostChipsWins() {
        game.addPlayer("Alice").placeBet(100);
        game.addPlayer("Bob");
        assertEquals("Bob", game.getWinners().get(0).getName());
    }

    @Test
    public void testGetWinnersBoundaryTieHasTwoWinners() {
        game.addPlayer("Alice");
        game.addPlayer("Bob");
        assertEquals(2, game.getWinners().size());
    }

    @Test
    public void testGetWinnersBadNoPlayers() {
        assertTrue(game.getWinners().isEmpty());
    }

    @Test
    public void testDeclareWinnerGoodAnnouncesWinner() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        BlackjackGame scripted = new BlackjackGame(TestHelper.scriptedUI("", output), new Dealer());
        scripted.addPlayer("Alice");
        scripted.declareWinner();
        assertTrue(output.toString().contains("Alice wins with 500 chips!"));
    }

    @Test
    public void testDeclareWinnerBoundaryNoPlayersHouseWins() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        new BlackjackGame(TestHelper.scriptedUI("", output), new Dealer()).declareWinner();
        assertTrue(output.toString().contains("The house wins!"));
    }

    // ----- playRound / play (UC2) -----

    @Test
    public void testPlayRoundGoodCountsRound() {
        // The player stands; if dealt Blackjack the extra "S" is simply never read
        BlackjackGame scripted = new BlackjackGame(TestHelper.scriptedUI("10\nS\n"), new Dealer());
        scripted.addPlayer("Alice");
        scripted.playRound();
        assertEquals(1, scripted.getRoundNumber());
    }

    @Test
    public void testPlayRoundGoodBetClearedAfterRound() {
        BlackjackGame scripted = new BlackjackGame(TestHelper.scriptedUI("10\nS\n"), new Dealer());
        BlackjackPlayer player = scripted.addPlayer("Alice");
        scripted.playRound();
        assertEquals(0, player.getBet());
    }

    @Test
    public void testPlayGoodWholeGameEndsWithWinner() {
        // 1 player, bet 10, stand, then N to stop. If Alice is dealt Blackjack, "S" is rejected as a Y/N answer.
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        BlackjackGame scripted = new BlackjackGame(TestHelper.scriptedUI("1\nAlice\n10\nS\nN\n", output),
                new Dealer());
        scripted.play();
        assertTrue(output.toString().contains("Alice wins with"));
    }
}
