/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

/**
 * The computer-controlled dealer. The dealer owns the deck and follows the hit-until-17 rule.
 */
public class Dealer extends BlackjackParticipant {

    public static final int STAND_TOTAL = 17;

    private Deck deck;

    public Dealer() {
        this(new Deck());
    }

    /**
     * Creates a dealer that deals from the given deck. Used to set up a known deck for testing.
     *
     * @param deck the deck to deal from
     */
    Dealer(Deck deck) {
        super("Dealer");
        this.deck = deck;
    }

    /**
     * Starts a round with a fresh, shuffled deck (UC4).
     */
    public void startRound() {
        deck.reset();
        getHand().clear();
    }

    /**
     * @param faceUp whether the card is dealt face up
     * @return the dealt card
     * @throws IllegalStateException if the deck is empty
     */
    public PlayingCard dealCard(boolean faceUp) {
        PlayingCard card = deck.dealCard();
        card.setFaceUp(faceUp);
        return card;
    }

    /**
     * @return the dealer's first face-up card, or null if the dealer has none
     */
    public PlayingCard getUpCard() {
        for (Card card : getHand().getCards()) {
            PlayingCard playingCard = (PlayingCard) card;
            if (playingCard.isFaceUp()) {
                return playingCard;
            }
        }
        return null;
    }

    /**
     * Turns the dealer's face-down card face up (UC6).
     */
    public void revealHoleCard() {
        for (Card card : getHand().getCards()) {
            ((PlayingCard) card).setFaceUp(true);
        }
    }

    /**
     * Reveals the hole card, then draws cards until the total is STAND_TOTAL or more (UC6).
     */
    @Override
    public void play() {
        revealHoleCard();
        while (getHand().getTotal() < STAND_TOTAL) {
            getHand().addCard(dealCard(true));
        }
    }
}
