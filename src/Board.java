package tictactoe;

/**
 * The 3x3 grid and the rules of the game. Cells are numbered 0-8, left to
 * right and top to bottom.
 */
public class Board {
    public static final int SIZE = 9;

    private static final int[][] LINES = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8},   // rows
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8},   // columns
        {0, 4, 8}, {2, 4, 6}               // diagonals
    };

    // A null cell is empty.
    private Mark[] cells = new Mark[SIZE];

    public Mark get(int cell) {
        return cells[cell];
    }

    public boolean isEmpty(int cell) {
        return cells[cell] == null;
    }

    public void place(int cell, Mark mark) {
        cells[cell] = mark;
    }

    public void clear(int cell) {
        cells[cell] = null;
    }

    public void reset() {
        cells = new Mark[SIZE];
    }

    /** Returns the three cells of the completed line, or null if there is none. */
    public int[] winningLine() {
        for (int[] line : LINES) {
            Mark first = cells[line[0]];
            if (first != null && first == cells[line[1]] && first == cells[line[2]]) {
                return line;
            }
        }
        return null;
    }

    /** Returns the winner, or null if nobody has won. */
    public Mark winner() {
        int[] line = winningLine();
        if (line == null) {
            return null;
        }
        return cells[line[0]];
    }

    public boolean isFull() {
        for (Mark cell : cells) {
            if (cell == null) {
                return false;
            }
        }
        return true;
    }

    public boolean isGameOver() {
        return winner() != null || isFull();
    }
}
