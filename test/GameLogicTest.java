package tictactoe;

/** Simple tests for the game rules and the AI. No test library needed. */
public class GameLogicTest {
    private static MinimaxAI ai = new MinimaxAI();
    private static int failures = 0;

    public static void main(String[] args) {
        // Rules
        check(board("XXX......").winner() == Mark.X, "row win");
        check(board("O..O..O..").winner() == Mark.O, "column win");
        check(board("X...X...X").winner() == Mark.X, "diagonal win");
        check(board(".........").winner() == null, "empty board has no winner");
        check(board("XOXXOOOXX").winner() == null, "draw has no winner");
        check(board("XOXXOOOXX").isGameOver(), "full board ends the game");

        // AI choices
        check(ai.findBestMove(board("OO.XX.X.."), Mark.O) == 2, "takes a winning move");
        check(ai.findBestMove(board("XX..O...."), Mark.O) == 2, "blocks the opponent");
        check(ai.findBestMove(board("XX.OO.X.."), Mark.O) == 5, "wins instead of blocking");

        // The AI should never lose, whether it moves first or second
        check(neverLoses(new Board(), Mark.X, Mark.X), "AI lost playing as X");
        check(neverLoses(new Board(), Mark.X, Mark.O), "AI lost playing as O");

        if (failures == 0) {
            System.out.println("All tests passed.");
        } else {
            System.out.println(failures + " test(s) failed.");
            System.exit(1);
        }
    }

    /** Tries every possible opponent move and checks the opponent never wins. */
    private static boolean neverLoses(Board board, Mark turn, Mark computer) {
        if (board.isGameOver()) {
            return board.winner() != computer.opponent();
        }

        if (turn == computer) {
            int cell = ai.findBestMove(board, computer);
            board.place(cell, turn);
            boolean result = neverLoses(board, turn.opponent(), computer);
            board.clear(cell);
            return result;
        }

        for (int cell = 0; cell < Board.SIZE; cell++) {
            if (board.isEmpty(cell)) {
                board.place(cell, turn);
                boolean result = neverLoses(board, turn.opponent(), computer);
                board.clear(cell);
                if (!result) {
                    return false;
                }
            }
        }
        return true;
    }

    /** Builds a board from nine characters: X, O, or . for empty. */
    private static Board board(String layout) {
        Board board = new Board();
        for (int i = 0; i < Board.SIZE; i++) {
            if (layout.charAt(i) == 'X') {
                board.place(i, Mark.X);
            } else if (layout.charAt(i) == 'O') {
                board.place(i, Mark.O);
            }
        }
        return board;
    }

    private static void check(boolean passed, String name) {
        if (!passed) {
            System.out.println("FAILED: " + name);
            failures++;
        }
    }
}
