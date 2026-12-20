/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

import static org.junit.Assert.assertEquals;

import java.util.HashSet;
import java.util.Set;
import org.junit.Test;

/**
 * Tests for Deck. Requirements R8 and R9 (UC4).
 */
public class DeckTest {

    @Test
    public void testConstructorGoodHas52Cards() {
        assertEquals(52, new Deck().cardsLeft());
    }

    @Test
    public void testConstructorGoodAllCardsUnique() {
        Deck deck = new Deck();
        Set<String> seen = new HashSet<>();
        while (deck.cardsLeft() > 0) {
            seen.add(deck.dealCard().toString());
        }
        assertEquals(52, seen.size());
    }

    @Test
    public void testDealCardGoodRemovesOneCard() {
        Deck deck = new Deck();
        deck.dealCard();
        assertEquals(51, deck.cardsLeft());
    }

    @Test
    public void testDealCardGoodReturnsTopCard() {
        Deck deck = TestHelper.stackedDeck(Rank.ACE, Rank.TWO);
        assertEquals(Rank.ACE, deck.dealCard().getRank());
    }

    @Test
    public void testDealCardBoundaryLastCard() {
        Deck deck = new Deck();
        for (int i = 0; i < 52; i++) {
            deck.dealCard();
        }
        assertEquals(0, deck.cardsLeft());
    }

    @Test(expected = IllegalStateException.class)
    public void testDealCardBadEmptyDeck() {
        Deck deck = new Deck();
        for (int i = 0; i < 53; i++) {
            deck.dealCard();
        }
    }

    @Test
    public void testResetGoodRefillsDeck() {
        Deck deck = new Deck();
        deck.dealCard();
        deck.dealCard();
        deck.reset();
        assertEquals(52, deck.cardsLeft());
    }

    @Test
    public void testResetBoundaryFromEmptyDeck() {
        Deck deck = TestHelper.stackedDeck();
        deck.reset();
        assertEquals(52, deck.cardsLeft());
    }
}
