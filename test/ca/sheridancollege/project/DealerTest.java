/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests for Dealer. Requirements R8, R9, R10, R17 and R18 (UC4, UC6).
 */
public class DealerTest {

    @Test
    public void testDealCardGoodFaceUp() {
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.KING));
        assertTrue(dealer.dealCard(true).isFaceUp());
    }

    @Test
    public void testDealCardGoodFaceDownIsHidden() {
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.KING));
        assertEquals("??", dealer.dealCard(false).toString());
    }

    @Test(expected = IllegalStateException.class)
    public void testDealCardBadEmptyDeck() {
        new Dealer(TestHelper.stackedDeck()).dealCard(true);
    }

    @Test
    public void testDealCardBoundaryLastCardInDeck() {
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.NINE));
        assertEquals(Rank.NINE, dealer.dealCard(true).getRank());
    }

    @Test
    public void testStartRoundGoodClearsHand() {
        Dealer dealer = new Dealer();
        TestHelper.giveCards(dealer, Rank.KING, Rank.FIVE);
        dealer.startRound();
        assertEquals(0, dealer.getHand().getCardCount());
    }

    @Test
    public void testStartRoundBoundaryRefillsEmptyDeck() {
        Dealer dealer = new Dealer(TestHelper.stackedDeck());
        dealer.startRound();
        assertNotNull(dealer.dealCard(true));
    }

    @Test
    public void testGetUpCardGood() {
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.KING, Rank.FIVE));
        dealer.getHand().addCard(dealer.dealCard(true));
        dealer.getHand().addCard(dealer.dealCard(false));
        assertEquals(Rank.KING, dealer.getUpCard().getRank());
    }

    @Test
    public void testGetUpCardBoundaryNoCards() {
        assertNull(new Dealer().getUpCard());
    }

    @Test
    public void testRevealHoleCardGood() {
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.KING, Rank.FIVE));
        dealer.getHand().addCard(dealer.dealCard(true));
        dealer.getHand().addCard(dealer.dealCard(false));
        dealer.revealHoleCard();
        assertEquals("KING of SPADES, FIVE of SPADES", dealer.getHand().toString());
    }

    @Test
    public void testPlayGoodRevealsHoleCard() {
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.KING, Rank.EIGHT));
        dealer.getHand().addCard(dealer.dealCard(true));
        dealer.getHand().addCard(dealer.dealCard(false));
        dealer.play();
        assertFalse(dealer.getHand().toString().contains("??"));
    }

    @Test
    public void testPlayGoodHitsBelow17() {
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.FIVE));
        TestHelper.giveCards(dealer, Rank.TEN, Rank.SIX);
        dealer.play();
        assertEquals(21, dealer.getHand().getTotal());
    }

    @Test
    public void testPlayGoodHitsUntilAtLeast17() {
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.TWO, Rank.THREE, Rank.FOUR, Rank.KING));
        TestHelper.giveCards(dealer, Rank.TWO, Rank.THREE);
        dealer.play();
        // 2 + 3 + 2 + 3 + 4 = 14, then the King busts the hand at 24
        assertEquals(24, dealer.getHand().getTotal());
    }

    @Test
    public void testPlayBoundaryStandsOn17() {
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.FIVE));
        TestHelper.giveCards(dealer, Rank.TEN, Rank.SEVEN);
        dealer.play();
        assertEquals(2, dealer.getHand().getCardCount());
    }

    @Test
    public void testPlayBoundaryStandsOnSoft17() {
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.FIVE));
        TestHelper.giveCards(dealer, Rank.ACE, Rank.SIX);
        dealer.play();
        assertEquals(2, dealer.getHand().getCardCount());
    }

    @Test
    public void testPlayBoundaryHitsOn16() {
        Dealer dealer = new Dealer(TestHelper.stackedDeck(Rank.TWO));
        TestHelper.giveCards(dealer, Rank.TEN, Rank.SIX);
        dealer.play();
        assertEquals(3, dealer.getHand().getCardCount());
    }
}
