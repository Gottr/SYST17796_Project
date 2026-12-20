# Blackjack – Use Cases and Requirements

SYST17796 Project. These use cases define the scope of the game. The numbers (UC1–UC9) match the
references in the source code comments, and the requirement IDs (R1–R26) are used by the
Test Results Report.

## Game rules (summary)

- 1 to 4 human players play against a computer dealer. Each player starts with 500 chips.
- Each round uses a fresh, shuffled 52-card deck.
- Card values: 2–10 at face value, Jack/Queen/King = 10, Ace = 11, or 1 when 11 would bust the hand.
- A *Blackjack* is exactly two cards totalling 21.
- The dealer reveals the hole card and hits until the total is 17 or more (the dealer stands on soft 17).
- Payouts (chips returned): Win = 2 × bet, Blackjack = bet + 3/2 × bet (rounded down), Push = bet, Lose = 0.
- A player with 0 chips is removed. The game ends when the players stop or nobody has chips left;
  the player with the most chips wins.
- Out of scope: splitting, doubling down, insurance, multiple decks.

---

## UC1 – Register Players

**Actor:** Player  **Precondition:** game has started.

1. System asks how many players (1–4).
2. Player enters the number.
3. For each player, system asks for a name; player enters it.
4. System creates each player with 500 chips.

**Alternate paths:** 2a. Not a number or outside 1–4 → error, ask again.
3a. Blank name → error, ask again. 3b. Name already taken → error, ask again.

| ID | Requirement |
|----|-------------|
| R1 | The game accepts 1 to 4 players and no more. |
| R2 | Each player has a unique, non-blank name. |
| R3 | Each player starts with 500 chips. |

## UC2 – Play a Round

**Actor:** Player, Dealer

1. System starts round N (UC3 → UC4 → UC5 → UC6 → UC7).
2. System removes any player with 0 chips.
3. System asks whether to play another round (Y/N).

**Alternate paths:** 1a. No players have chips left → game ends (UC9). 3a. N → game ends (UC9).

| ID | Requirement |
|----|-------------|
| R4 | Players with 0 chips are removed from the table after a round. |
| R5 | Every player's hand and bet are cleared at the start of each round. |

## UC3 – Place Bet

**Actor:** Player

1. System asks the player for a bet between 1 and their chip balance.
2. Player enters the bet; system deducts it from their chips.

**Alternate path:** 2a. Bet below 1, above the balance, or not a number → error, ask again.

| ID | Requirement |
|----|-------------|
| R6 | A bet must be from 1 up to the player's chip balance. |
| R7 | Placing a bet deducts it from the player's chips. |

## UC4 – Deal Initial Cards

**Actor:** Dealer

1. Dealer starts the round with a fresh, shuffled 52-card deck.
2. Dealer deals two face-up cards to each player, and one face-up and one face-down (hole) card to
   themselves.

**Alternate path:** 2a. A player with a Blackjack skips their turn.

| ID | Requirement |
|----|-------------|
| R8 | A new deck holds 52 unique cards (13 ranks × 4 suits). |
| R9 | Dealing removes the top card from the deck; dealing from an empty deck is an error. |
| R10 | The dealer's hole card is face down and shown as "??"; the up card is visible. |
| R11 | Each card has its Blackjack value (2–10, face cards 10, Ace 11). |

## UC5 – Take Player Turn

**Actor:** Player

1. System shows the player's hand and total.
2. Player chooses Hit (H), Stand (S) or Help (?).
3. Hit: player receives a card; repeat from 1. Stand: turn ends.

**Alternate paths:** 2a. Invalid choice → error, ask again. 2b. ? → rules are shown, ask again.
3a. Total over 21 → bust, turn ends. 3b. Total is exactly 21 → turn ends.

| ID | Requirement |
|----|-------------|
| R12 | A hand's total counts each Ace as 11 unless that would go over 21, then as 1. |
| R13 | A hand over 21 is bust. |
| R14 | Exactly two cards totalling 21 is a Blackjack. |
| R15 | Hit adds one card; Stand ends the turn; a player cannot hit at 21 or more. |
| R16 | Only H, S or ? is accepted as a turn choice. |

## UC6 – Dealer Turn

**Actor:** Dealer

1. Dealer reveals the hole card.
2. Dealer hits until the total is 17 or more, then stands.

| ID | Requirement |
|----|-------------|
| R17 | The dealer reveals the hole card before playing. |
| R18 | The dealer hits below 17 and stands on 17 or more. |

## UC7 – Settle Bets

**Actor:** System

1. For each player, system compares the hand with the dealer's and decides Win, Blackjack, Push or Lose.
2. System pays the player and clears the bet.

| ID | Requirement |
|----|-------------|
| R19 | A bust player loses, even if the dealer also busts. |
| R20 | A player beats a bust dealer or a lower dealer total; equal totals push. |
| R21 | A player Blackjack beats a dealer 21 made of 3+ cards; two Blackjacks push. |
| R22 | Payouts: Win 2×bet, Blackjack bet + 3/2×bet (rounded down), Push bet, Lose 0. |

## UC8 – View Game Status

**Actor:** Player

1. System shows the round number, the dealer's up card, and each player's chips, bet, hand and total.

| ID | Requirement |
|----|-------------|
| R23 | The status shows the round, dealer up card and every player's chips, bet and total, but never the hole card. |

## UC9 – Declare Winner

**Actor:** System

1. System shows the final standings.
2. System announces the player with the most chips.

**Alternate paths:** 2a. Players tie → all tied players are announced.
2b. No players left → the dealer (house) wins.

| ID | Requirement |
|----|-------------|
| R24 | The player with the most chips wins. |
| R25 | Tied players are all declared winners. |
| R26 | If no players are left, the house wins. |
