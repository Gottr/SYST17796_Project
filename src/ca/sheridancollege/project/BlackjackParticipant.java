/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

/**
 * Anyone at the Blackjack table, player or dealer. Each participant owns exactly one hand.
 */
public abstract class BlackjackParticipant extends Player {

    private BlackjackHand hand;

    public BlackjackParticipant(String name) {
        super(name);
        this.hand = new BlackjackHand();
    }

    public BlackjackHand getHand() {
        return hand;
    }
}
