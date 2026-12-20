/**
 * SYST17796 Project - Blackjack
 * Authors: [team member names]
 * Date: [date]
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Runs a Blackjack session: registration, rounds, and the final winner.
 */
public class BlackjackGame extends Game {

    public static final int MAX_PLAYERS = 4;

    private Dealer dealer;
    private ConsoleUI ui;
    private int roundNumber;

    public BlackjackGame() {
        this(new ConsoleUI(), new Dealer());
    }

    /**
     * Creates a game with the given console and dealer. Used to script input and set up a known deck for testing.
     */
    BlackjackGame(ConsoleUI ui, Dealer dealer) {
        super("Blackjack");
        this.dealer = dealer;
        this.ui = ui;
        this.roundNumber = 0;
    }

    /**
     * Registers the players, then plays rounds until the players stop or run out of chips.
     */
    @Override
    public void play() {
        ui.show("Welcome to " + getName() + "!");
        registerPlayers();
        boolean keepPlaying = true;
        while (keepPlaying) {
            playRound();
            removeBrokePlayers();
            keepPlaying = !getPlayers().isEmpty()
                    && ui.readChoice("Play another round? (Y/N): ", "YN") == 'Y';
        }
        declareWinner();
    }

    /**
     * Shows the final standings and the player with the most chips (UC9).
     */
    @Override
    public void declareWinner() {
        ui.show("===== Final standings =====");
        for (BlackjackPlayer player : getBlackjackPlayers()) {
            ui.show(player.getName() + ": " + player.getChips() + " chips");
        }
        List<BlackjackPlayer> winners = getWinners();
        if (winners.isEmpty()) {
            ui.show("No players have chips left. The house wins!");
        } else if (winners.size() == 1) {
            ui.show(winners.get(0).getName() + " wins with " + winners.get(0).getChips() + " chips!");
        } else {
            StringBuilder names = new StringBuilder();
            for (BlackjackPlayer winner : winners) {
                if (names.length() > 0) {
                    names.append(", ");
                }
                names.append(winner.getName());
            }
            ui.show("It's a tie between " + names + " with " + winners.get(0).getChips() + " chips!");
        }
    }

    /**
     * Adds a player with STARTING_CHIPS to the table (UC1).
     *
     * @param name the player's name
     * @return the new player
     * @throws IllegalStateException if the table already has MAX_PLAYERS players
     * @throws IllegalArgumentException if the name is blank or already taken
     */
    public BlackjackPlayer addPlayer(String name) {
        if (getPlayers().size() >= MAX_PLAYERS) {
            throw new IllegalStateException("The table is full (" + MAX_PLAYERS + " players).");
        }
        for (Player player : getPlayers()) {
            if (name != null && player.getName().equalsIgnoreCase(name.trim())) {
                throw new IllegalArgumentException("The name " + name.trim() + " is already taken.");
            }
        }
        BlackjackPlayer player = new BlackjackPlayer(name == null ? null : name.trim(), dealer, ui);
        getPlayers().add(player);
        return player;
    }

    /**
     * @return the players with the most chips; empty if there are no players
     */
    public List<BlackjackPlayer> getWinners() {
        List<BlackjackPlayer> winners = new ArrayList<>();
        int best = -1;
        for (BlackjackPlayer player : getBlackjackPlayers()) {
            if (player.getChips() > best) {
                best = player.getChips();
                winners.clear();
            }
            if (player.getChips() == best) {
                winners.add(player);
            }
        }
        return winners;
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    /**
     * Asks for 1 to MAX_PLAYERS players and their names (UC1).
     */
    void registerPlayers() {
        int count = ui.readInt("How many players (1-" + MAX_PLAYERS + ")? ", 1, MAX_PLAYERS);
        for (int i = 1; i <= count; i++) {
            boolean added = false;
            while (!added) {
                String name = ui.readName("Name of player " + i + ": ");
                try {
                    addPlayer(name);
                    added = true;
                } catch (IllegalArgumentException e) {
                    ui.show(e.getMessage());
                }
            }
        }
    }

    /**
     * Plays one round: bets, deal, player turns, dealer turn, settlement (UC2).
     */
    void playRound() {
        roundNumber++;
        List<BlackjackPlayer> players = getBlackjackPlayers();
        dealer.startRound();
        for (BlackjackPlayer player : players) {
            player.getHand().clear();
            player.clearBet();
        }
        ui.show("===== Round " + roundNumber + ": place your bets =====");
        for (BlackjackPlayer player : players) {
            int amount = ui.readInt(player.getName() + ", you have " + player.getChips()
                    + " chips. Your bet (" + BlackjackPlayer.MIN_BET + "-" + player.getChips() + "): ",
                    BlackjackPlayer.MIN_BET, player.getChips());
            player.placeBet(amount);
        }
        dealInitialCards(players);
        ui.showStatus(players, dealer, roundNumber);

        boolean anyPlayerStanding = false;
        for (BlackjackPlayer player : players) {
            if (player.getHand().isBlackjack()) {
                ui.show(player.getName() + " has Blackjack!");
            } else {
                player.play();
            }
            if (!player.getHand().isBust()) {
                anyPlayerStanding = true;
            }
        }

        if (anyPlayerStanding) {
            dealer.play();
        } else {
            dealer.revealHoleCard();
        }
        ui.show("Dealer's hand: " + dealer.getHand() + " (total " + dealer.getHand().getTotal() + ")");
        settleRound();
    }

    /**
     * Pays out every player's bet (UC7).
     */
    void settleRound() {
        for (BlackjackPlayer player : getBlackjackPlayers()) {
            RoundResult result = determineResult(player);
            int payout = result.getPayout(player.getBet());
            player.receivePayout(payout);
            ui.show(player.getName() + ": " + result + ", receives " + payout + " chips (now " + player.getChips()
                    + ").");
            player.clearBet();
        }
    }

    /**
     * @return the outcome of this player's hand against the dealer's
     */
    RoundResult determineResult(BlackjackPlayer player) {
        BlackjackHand playerHand = player.getHand();
        BlackjackHand dealerHand = dealer.getHand();
        if (playerHand.isBust()) {
            return RoundResult.LOSE;
        }
        if (playerHand.isBlackjack()) {
            return dealerHand.isBlackjack() ? RoundResult.PUSH : RoundResult.BLACKJACK;
        }
        if (dealerHand.isBlackjack()) {
            return RoundResult.LOSE;
        }
        if (dealerHand.isBust() || playerHand.getTotal() > dealerHand.getTotal()) {
            return RoundResult.WIN;
        }
        if (playerHand.getTotal() == dealerHand.getTotal()) {
            return RoundResult.PUSH;
        }
        return RoundResult.LOSE;
    }

    /**
     * Removes any player with 0 chips (UC2, path 1a).
     */
    void removeBrokePlayers() {
        Iterator<Player> it = getPlayers().iterator();
        while (it.hasNext()) {
            BlackjackPlayer player = (BlackjackPlayer) it.next();
            if (player.getChips() == 0) {
                ui.show(player.getName() + " is out of chips and leaves the table.");
                it.remove();
            }
        }
    }

    /**
     * Deals two face-up cards to each player, and one face-up and one face-down card to the dealer (UC4).
     */
    private void dealInitialCards(List<BlackjackPlayer> players) {
        for (int pass = 0; pass < 2; pass++) {
            for (BlackjackPlayer player : players) {
                player.getHand().addCard(dealer.dealCard(true));
            }
            boolean faceUp = pass == 0;
            dealer.getHand().addCard(dealer.dealCard(faceUp));
        }
    }

    /**
     * @return the players at the table as Blackjack players
     */
    private List<BlackjackPlayer> getBlackjackPlayers() {
        List<BlackjackPlayer> players = new ArrayList<>();
        for (Player player : getPlayers()) {
            players.add((BlackjackPlayer) player);
        }
        return players;
    }
}
