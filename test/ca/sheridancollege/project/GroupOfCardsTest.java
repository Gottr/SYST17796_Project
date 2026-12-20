/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/**
 * Tests for GroupOfCards, the base class of the deck and every hand. Requirement R9 (UC4).
 */
public class GroupOfCardsTest {

    private static final int GROUP_SIZE = 3;

    private GroupOfCards group;

    @Before
    public void setUp() {
        group = new GroupOfCards(GROUP_SIZE);
    }

    @Test
    public void testAddCardGood() {
        group.addCard(TestHelper.card(Rank.FIVE));
        assertEquals(1, group.getCards().size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddCardBadNullCard() {
        group.addCard(null);
    }

    @Test
    public void testAddCardBoundaryFillsToMaximumSize() {
        for (int i = 0; i < GROUP_SIZE; i++) {
            group.addCard(TestHelper.card(Rank.TWO));
        }
        assertEquals(GROUP_SIZE, group.getCards().size());
    }

    @Test(expected = IllegalStateException.class)
    public void testAddCardBadOverMaximumSize() {
        for (int i = 0; i <= GROUP_SIZE; i++) {
            group.addCard(TestHelper.card(Rank.TWO));
        }
    }

    @Test
    public void testRemoveTopCardGoodReturnsLastCardAdded() {
        PlayingCard top = TestHelper.card(Rank.KING);
        group.addCard(TestHelper.card(Rank.TWO));
        group.addCard(top);
        assertSame(top, group.removeTopCard());
    }

    @Test
    public void testRemoveTopCardBoundaryLastCardLeavesGroupEmpty() {
        group.addCard(TestHelper.card(Rank.TWO));
        group.removeTopCard();
        assertTrue(group.getCards().isEmpty());
    }

    @Test(expected = IllegalStateException.class)
    public void testRemoveTopCardBadEmptyGroup() {
        group.removeTopCard();
    }

    @Test
    public void testClearGood() {
        group.addCard(TestHelper.card(Rank.TWO));
        group.addCard(TestHelper.card(Rank.THREE));
        group.clear();
        assertTrue(group.getCards().isEmpty());
    }

    @Test
    public void testClearBoundaryAlreadyEmpty() {
        group.clear();
        assertTrue(group.getCards().isEmpty());
    }
}
