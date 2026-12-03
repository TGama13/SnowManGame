# SnowMan Game

This is a simple Java game inspired by **A Good Snowman Is Hard to Build**.

## About the Game

The goal is to build a complete snowman.

## Gameplay and Rules

The game includes the following features:

- **Snowball growth** — When you push a snowball off a snow-covered tile, it grows. Snowballs have three sizes: small, average, and big. Big snowballs cannot grow any further.
- **Snowball combinations** — Combine snowballs of different sizes to create partial snowmen. The available combinations are average-small, big-small, and big-average. Combining the big-average snowball with a small snowball creates a snowman.
- **Building a snowman** — Build a snowman by combining a big, an average, and a small snowball, or by combining a big-average snowball with a small one.
- **Undo and redo** — Undo the most recent move or redo a move that you have undone. These options are available from the menu, the buttons, and the `U` and `R` keys.
- **Obstacles and board tiles** — Move across snow-covered tiles, push snowballs, and avoid obstacles.
- **Level restart** — Restart the current level and restore the board to its starting state.
- **Move counter and scores** — The game counts moves and records a score when you complete a level.
- **Top scores** — View the three lowest-move scores saved by the game.
- **Move history** — View a text history of the character's previous positions.
- **Level progression** — After completing a level, choose to restart, continue to the next level, or select a text file.
- **Saved completion record** — The game saves the completed level's board, move count, move history, and snowman's position in a text file.
- **Background music** — Background music plays when a level begins.
- **Load a level from a file** — The game opens a file picker, but the selected file is currently only read and printed; it is not loaded as a playable level.

## How to Play

Move the character around the board and push snowballs to build a snowman. When you push a snowball off a snow-covered tile, it grows: small snowballs become average, and average snowballs become big. Big snowballs cannot grow further.

Combine snowballs by pushing one into another. A small snowball can combine with an average or big snowball, and an average snowball can combine with a big one. These combinations create partial snowmen. Push a small snowball into a big-average snowball to complete the snowman and finish the level. Blocks and completed snowmen cannot be pushed through.

## Controls

| Key | Action |
| --- | --- |
| `W` | Move up |
| `A` | Move left |
| `S` | Move down |
| `D` | Move right |
| `U` | Undo the previous move |
| `R` | Redo an undone move |

Undo and redo are also available from the on-screen menu and buttons.

## Screenshots

[Add a screenshot or GIF of the game here.]

## Requirements and How to Run

- Java Development Kit (JDK) 17 or later
- No separate Maven installation is needed when using the included Maven Wrapper
- A desktop environment that can display the JavaFX game window

Clone or download the repository, open a terminal in the project directory, and run:

```bash
./mvnw clean javafx:run
```

On Windows, run:

```bat
mvnw.cmd clean javafx:run
```

The game starts at Level 1 and asks you to enter a player name of up to three characters.

## Tests

Run the automated tests with the Maven Wrapper:

```bash
./mvnw test
```

On Windows, run:

```bat
mvnw.cmd test
```

The tests cover character movement, snowball growth, snowball combinations, and building a snowman.
