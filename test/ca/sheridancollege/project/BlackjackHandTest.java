/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

import static ca.sheridancollege.project.TestHelper.hand;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests for BlackjackHand. Requirements R12, R13 and R14 (UC5).
 */
public class BlackjackHandTest {

    @Test
    public void testGetTotalGood() {
        assertEquals(17, hand(Rank.KING, Rank.SEVEN).getTotal());
    }

    @Test
    public void testGetTotalGoodAceCountsEleven() {
        assertEquals(20, hand(Rank.ACE, Rank.NINE).getTotal());
    }

    @Test
    public void testGetTotalGoodAceCountsOneWhenElevenWouldBust() {
        assertEquals(15, hand(Rank.ACE, Rank.NINE, Rank.FIVE).getTotal());
    }

    @Test
    public void testGetTotalBoundaryTwoAces() {
        assertEquals(12, hand(Rank.ACE, Rank.ACE).getTotal());
    }

    @Test
    public void testGetTotalBoundaryFourAcesAndSeven() {
        // 11 + 1 + 1 + 1 + 7 = 21: only one Ace can stay at 11
        assertEquals(21, hand(Rank.ACE, Rank.ACE, Rank.ACE, Rank.ACE, Rank.SEVEN).getTotal());
    }

    @Test
    public void testGetTotalBoundaryEmptyHand() {
        assertEquals(0, new BlackjackHand().getTotal());
    }

    @Test
    public void testIsBustGood() {
        assertTrue(hand(Rank.KING, Rank.QUEEN, Rank.TWO).isBust());
    }

    @Test
    public void testIsBustBad() {
        assertFalse(hand(Rank.KING, Rank.SIX).isBust());
    }

    @Test
    public void testIsBustBoundaryExactly21() {
        assertFalse(hand(Rank.KING, Rank.FIVE, Rank.SIX).isBust());
    }

    @Test
    public void testIsBustBoundarySoftHandOver21() {
        // ACE + KING + QUEEN would be 31, but the Ace counts 1 so the total is 21
        assertFalse(hand(Rank.ACE, Rank.KING, Rank.QUEEN).isBust());
    }

    @Test
    public void testIsBlackjackGood() {
        assertTrue(hand(Rank.ACE, Rank.KING).isBlackjack());
    }

    @Test
    public void testIsBlackjackBadThreeCardsTotalling21() {
        assertFalse(hand(Rank.SEVEN, Rank.SEVEN, Rank.SEVEN).isBlackjack());
    }

    @Test
    public void testIsBlackjackBoundaryTwoCardsTotalling20() {
        assertFalse(hand(Rank.KING, Rank.QUEEN).isBlackjack());
    }

    @Test
    public void testAddCardGood() {
        BlackjackHand hand = new BlackjackHand();
        hand.addCard(TestHelper.card(Rank.TWO));
        assertEquals(1, hand.getCardCount());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddCardBadNullCard() {
        new BlackjackHand().addCard(null);
    }

    @Test(expected = IllegalStateException.class)
    public void testAddCardBoundaryMoreThanMaximumCards() {
        BlackjackHand hand = new BlackjackHand();
        for (int i = 0; i <= BlackjackHand.MAX_CARDS; i++) {
            hand.addCard(TestHelper.card(Rank.TWO));
        }
    }

    @Test
    public void testToStringGood() {
        BlackjackHand hand = new BlackjackHand();
        hand.addCard(new PlayingCard(Rank.ACE, Suit.SPADES));
        hand.addCard(new PlayingCard(Rank.KING, Suit.HEARTS));
        assertEquals("ACE of SPADES, KING of HEARTS", hand.toString());
    }

    @Test
    public void testToStringBoundaryEmptyHand() {
        assertEquals("", new BlackjackHand().toString());
    }
}
