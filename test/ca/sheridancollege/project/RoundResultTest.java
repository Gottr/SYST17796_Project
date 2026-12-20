/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Tests for RoundResult.getPayout. Requirement R22 (UC7).
 */
public class RoundResultTest {

    @Test
    public void testGetPayoutGoodWinPaysDouble() {
        assertEquals(200, RoundResult.WIN.getPayout(100));
    }

    @Test
    public void testGetPayoutGoodBlackjackPaysThreeToTwo() {
        assertEquals(250, RoundResult.BLACKJACK.getPayout(100));
    }

    @Test
    public void testGetPayoutGoodPushReturnsBet() {
        assertEquals(100, RoundResult.PUSH.getPayout(100));
    }

    @Test
    public void testGetPayoutGoodLosePaysNothing() {
        assertEquals(0, RoundResult.LOSE.getPayout(100));
    }

    @Test
    public void testGetPayoutBoundaryBlackjackOddBetRoundsDown() {
        // 3 + (3 x 3/2 = 4.5, rounded down to 4) = 7
        assertEquals(7, RoundResult.BLACKJACK.getPayout(3));
    }

    @Test
    public void testGetPayoutBoundaryMinimumBet() {
        assertEquals(2, RoundResult.WIN.getPayout(1));
    }

    @Test
    public void testGetPayoutBoundaryZeroBet() {
        assertEquals(0, RoundResult.WIN.getPayout(0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetPayoutBadNegativeBet() {
        RoundResult.WIN.getPayout(-1);
    }
}
