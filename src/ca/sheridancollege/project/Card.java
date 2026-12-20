/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

/**
 * A class to be used as the base Card class for the assignment. Must be general enough to be instantiated for any Card
 */
public abstract class Card {
    //default modifier for child classes

    /**
     * Implement this method for their specific children classes
     *
     * @return a String representation of a card. Could be an UNO card, a regular playing card etc.
     */
    @Override
    public abstract String toString();

}
