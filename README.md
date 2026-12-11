# Tic-Tac-Toe with a Minimax Opponent

A desktop tic-tac-toe game written in Java with Swing.

## Features

- Single player against the computer, as X (moves first) or O
- Two players on the same computer
- Score keeping and highlighted winning line

## Run

Requires JDK 17 or newer. From this folder:

```
javac -d out src/*.java
java -cp out tictactoe.Main
```

## Test

```
javac -d out src/*.java test/*.java
java -cp out tictactoe.GameLogicTest
```

## How the AI works

The computer uses **minimax**, a recursive search of the game tree. It tries
each legal move, then every reply to it, and so on until the game ends.
Finished games are scored from the computer's point of view:

| Result | Score        |
|--------|--------------|
| Win    | `10 - depth` |
| Draw   | `0`          |
| Loss   | `depth - 10` |

The computer picks the highest score on its own turns and assumes the opponent
picks the lowest. Including the depth makes it win quickly and lose slowly.

Tic-tac-toe is small enough to search completely, so the computer never loses.
A bigger game would need alpha-beta pruning or a depth limit.

## Files

| File             | Purpose                       |
|------------------|-------------------------------|
| `Mark.java`      | X and O                       |
| `Board.java`     | The grid and the game rules   |
| `MinimaxAI.java` | The computer opponent         |
| `GamePanel.java` | Swing interface and turns     |
| `Main.java`      | Opens the window              |
