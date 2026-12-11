package tictactoe;

/**
 * Computer opponent that uses the minimax algorithm. It looks at every possible
 * way the game could continue, so it never loses.
 *
 * Scores are from the computer's point of view: positive is a win, negative is
 * a loss and zero is a draw. The depth (number of moves made) is included so
 * that the computer prefers to win quickly and to lose slowly.
 */
public class MinimaxAI {

    /** Returns the best cell for the given mark. The game must not be over. */
    public int findBestMove(Board board, Mark computer) {
        int bestScore = Integer.MIN_VALUE;
        int bestCell = -1;

        for (int cell = 0; cell < Board.SIZE; cell++) {
            if (board.isEmpty(cell)) {
                board.place(cell, computer);
                int score = minimax(board, computer, computer.opponent(), 1);
                board.clear(cell);   // undo the trial move

                if (score > bestScore) {
                    bestScore = score;
                    bestCell = cell;
                }
            }
        }
        return bestCell;
    }

    /**
     * Returns the score of the current position, assuming both players play
     * their best from here on.
     */
    private int minimax(Board board, Mark computer, Mark turn, int depth) {
        // Base cases: the game is over.
        Mark winner = board.winner();
        if (winner == computer) {
            return 10 - depth;
        }
        if (winner != null) {
            return depth - 10;
        }
        if (board.isFull()) {
            return 0;
        }

        // The computer wants the highest score, the opponent wants the lowest.
        boolean maximizing = (turn == computer);
        int best = maximizing ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (int cell = 0; cell < Board.SIZE; cell++) {
            if (board.isEmpty(cell)) {
                board.place(cell, turn);
                int score = minimax(board, computer, turn.opponent(), depth + 1);
                board.clear(cell);

                if (maximizing) {
                    best = Math.max(best, score);
                } else {
                    best = Math.min(best, score);
                }
            }
        }
        return best;
    }
}
