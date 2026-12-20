/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests for PlayingCard. Requirements R10 and R11 (UC4).
 */
public class PlayingCardTest {

    @Test
    public void testGetValueGood() {
        assertEquals(10, new PlayingCard(Rank.KING, Suit.HEARTS).getValue());
    }

    @Test
    public void testGetValueBoundaryLowestRank() {
        assertEquals(2, new PlayingCard(Rank.TWO, Suit.CLUBS).getValue());
    }

    @Test
    public void testGetValueBoundaryAce() {
        assertEquals(11, new PlayingCard(Rank.ACE, Suit.DIAMONDS).getValue());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorBadNullRank() {
        new PlayingCard(null, Suit.HEARTS);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorBadNullSuit() {
        new PlayingCard(Rank.ACE, null);
    }

    @Test
    public void testConstructorGoodDealtFaceUp() {
        assertTrue(new PlayingCard(Rank.FIVE, Suit.CLUBS).isFaceUp());
    }

    @Test
    public void testToStringGood() {
        assertEquals("KING of HEARTS", new PlayingCard(Rank.KING, Suit.HEARTS).toString());
    }

    @Test
    public void testToStringGoodFaceDownHidden() {
        PlayingCard card = new PlayingCard(Rank.KING, Suit.HEARTS);
        card.setFaceUp(false);
        assertEquals("??", card.toString());
    }

    @Test
    public void testSetFaceUpGoodTurnsCardDown() {
        PlayingCard card = new PlayingCard(Rank.QUEEN, Suit.SPADES);
        card.setFaceUp(false);
        assertFalse(card.isFaceUp());
    }
}
