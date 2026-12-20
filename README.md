# Tic-Tac-Toe (Java, OOP & Low-Level Design)

A configurable **N×N** console-based Tic-Tac-Toe game built in Java following clean OOP principles and Low-Level Design (LLD) patterns.

## Key Features
- **Configurable N×N Board:** Supports any board size >= 3 with `N - 1` players.
- **O(1) Win Detection:** Tracks row, column, and diagonal symbol counts using `HashMap` instead of rescanning the board.
- **Move Undo:** Stack-based undo support that safely reverts both board state and win-count maps.
- **Pluggable Bot Strategy:** Uses the **Strategy Pattern** (`BotPlayingStrategy`) for easy AI difficulty swapping.
- **Input Validation:** Handles out-of-bounds moves, occupied cells, duplicate symbols, and non-numeric inputs gracefully.

## How to Run Locally
```bash
javac -d out src/*.java
java -cp out Main
