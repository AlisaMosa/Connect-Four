# Connect Four

A console-based two-player Connect Four game written in Kotlin. Players take turns dropping discs (`o` and `*`) into a customizable vertical grid, aiming to align four of their pieces horizontally, vertically, or diagonally before their opponent does.

## Features
* **Customizable Board Dimensions:** Supports any board size from `5 × 5` up to `9 × 9` (with a quick `Enter` shortcut for the classic `6 × 7` grid).
* **Single & Multi-Game Modes:** Play a single match or a multi-round tournament with alternating starting players and automatic score tracking (`2` points for a win, `1` point each for a draw).
* **Unicode Box-Drawing Board:** Clean console rendering with column numbering and framed cells (`║`, `╚═`, `╩═`, `╝`).
* **Input & Move Validation:**
  * Regex validation for board dimensions (`Rows x Columns`).
  * Column range checks and full-column detection.
  * Graceful exit at any turn via the `end` command.
* **Win & Draw Detection:** Automatically checks horizontal, vertical, and both diagonal alignments, as well as full-board draws.

## Example Gameplay
```text
Connect Four
First player's name:
Alice
Second player's name:
Bob
Set the board dimensions (Rows x Columns)
Press Enter for default (6 x 7)

Do you want to play single or multiple games?
For a single game, input 1 or press Enter
Input a number of games:

Alice VS Bob
6 X 7 board
Single game
 1 2 3 4 5 6 7
║ ║ ║ ║ ║ ║ ║ ║
║ ║ ║ ║ ║ ║ ║ ║
║ ║ ║ ║ ║ ║ ║ ║
║ ║ ║ ║ ║ ║ ║ ║
║ ║ ║ ║ ║ ║ ║ ║
║ ║ ║ ║ ║ ║ ║ ║
╚═╩═╩═╩═╩═╩═╩═╝
Alice's turn:
4
```
