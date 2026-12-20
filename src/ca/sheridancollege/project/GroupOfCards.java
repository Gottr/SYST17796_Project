/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A concrete class that represents any grouping of cards for a Game. HINT, you might want to subclass this more than
 * once. The group of cards has a maximum size attribute which is flexible for reuse.
 *
 * Changed in Deliverable 2: the card list is now created in the constructor, and subclasses change it through
 * addCard(), removeTopCard() and clear().
 */
public class GroupOfCards {

    //The group of cards, stored in a List
    private List<Card> cards;
    private int size;//the size of the grouping

    public GroupOfCards(int size) {
        this.size = size;
        this.cards = new ArrayList<>();
    }

    /**
     * A method that will get the group of cards as a List
     *
     * @return the group of cards.
     */
    public List<Card> getCards() {
        return cards;
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    /**
     * @return the size of the group of cards
     */
    public int getSize() {
        return size;
    }

    /**
     * @param size the max size for the group of cards
     */
    public void setSize(int size) {
        this.size = size;
    }

    /**
     * Adds a card to the top of this group.
     *
     * @param card the card to add
     * @throws IllegalArgumentException if the card is null
     * @throws IllegalStateException if the group already holds its maximum size
     */
    protected void addCard(Card card) {
        if (card == null) {
            throw new IllegalArgumentException("Cannot add a null card.");
        }
        if (cards.size() >= size) {
            throw new IllegalStateException("This group is full (" + size + " cards).");
        }
        cards.add(card);
    }

    /**
     * Removes and returns the top card of this group.
     *
     * @return the removed card
     * @throws IllegalStateException if the group is empty
     */
    protected Card removeTopCard() {
        if (cards.isEmpty()) {
            throw new IllegalStateException("There are no cards left.");
        }
        return cards.remove(cards.size() - 1);
    }

    /**
     * Removes every card from this group.
     */
    public void clear() {
        cards.clear();
    }

}//end class
