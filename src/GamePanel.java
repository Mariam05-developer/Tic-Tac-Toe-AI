package tictactoe;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

/** The game screen: options at the top, the board, then status and score. */
public class GamePanel extends JPanel {
    private Board board = new Board();
    private MinimaxAI ai = new MinimaxAI();

    private JButton[] buttons = new JButton[Board.SIZE];
    private JComboBox<String> modeBox =
            new JComboBox<>(new String[] {"vs Computer", "Two players"});
    private JComboBox<Mark> sideBox = new JComboBox<>(Mark.values());
    private JLabel sideLabel = new JLabel("You play:");
    private JLabel statusLabel = new JLabel("", SwingConstants.CENTER);
    private JLabel scoreLabel = new JLabel("", SwingConstants.CENTER);

    // Waits a moment before the computer moves. Using a Timer instead of
    // Thread.sleep keeps the window from freezing.
    private Timer computerTimer = new Timer(400, e -> playComputerMove());

    private Mark turn = Mark.X;
    private int xWins;
    private int oWins;
    private int draws;

    public GamePanel() {
        setLayout(new BorderLayout());
        computerTimer.setRepeats(false);

        add(createOptions(), BorderLayout.NORTH);
        add(createBoard(), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);

        newGame();
    }

    private JPanel createOptions() {
        JPanel panel = new JPanel();
        panel.add(modeBox);
        panel.add(sideLabel);
        panel.add(sideBox);

        modeBox.addActionListener(e -> newMatch());
        sideBox.addActionListener(e -> newMatch());
        return panel;
    }

    private JPanel createBoard() {
        JPanel panel = new JPanel(new GridLayout(3, 3));
        panel.setPreferredSize(new Dimension(360, 360));

        for (int i = 0; i < Board.SIZE; i++) {
            int cell = i;
            buttons[i] = new JButton();
            buttons[i].setFont(new Font("SansSerif", Font.BOLD, 64));
            buttons[i].setBackground(Color.WHITE);
            buttons[i].addActionListener(e -> playHumanMove(cell));
            panel.add(buttons[i]);
        }
        return panel;
    }

    private JPanel createFooter() {
        JButton newGameButton = new JButton("New game");
        newGameButton.addActionListener(e -> newGame());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(newGameButton);

        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 18));

        JPanel panel = new JPanel(new GridLayout(3, 1));
        panel.add(statusLabel);
        panel.add(scoreLabel);
        panel.add(buttonPanel);
        return panel;
    }

    private boolean vsComputer() {
        return modeBox.getSelectedIndex() == 0;
    }

    private Mark humanMark() {
        return (Mark) sideBox.getSelectedItem();
    }

    private boolean isComputerTurn() {
        return vsComputer() && turn != humanMark();
    }

    /** Called when the mode or side changes. Resets the score too. */
    private void newMatch() {
        xWins = 0;
        oWins = 0;
        draws = 0;
        sideLabel.setVisible(vsComputer());
        sideBox.setVisible(vsComputer());
        newGame();
    }

    private void newGame() {
        computerTimer.stop();   // cancel any computer move that is still waiting
        board.reset();
        turn = Mark.X;
        updateScreen();

        if (isComputerTurn()) {
            computerTimer.restart();
        }
    }

    private void playHumanMove(int cell) {
        if (board.isGameOver() || isComputerTurn() || !board.isEmpty(cell)) {
            return;
        }
        makeMove(cell);
    }

    private void playComputerMove() {
        makeMove(ai.findBestMove(board, turn));
    }

    private void makeMove(int cell) {
        board.place(cell, turn);

        if (board.isGameOver()) {
            updateScore();
            updateScreen();
            return;
        }

        turn = turn.opponent();
        updateScreen();

        if (isComputerTurn()) {
            computerTimer.restart();
        }
    }

    private void updateScore() {
        Mark winner = board.winner();
        if (winner == Mark.X) {
            xWins++;
        } else if (winner == Mark.O) {
            oWins++;
        } else {
            draws++;
        }
    }

    /** Redraws the buttons and labels to match the board. */
    private void updateScreen() {
        for (int i = 0; i < Board.SIZE; i++) {
            Mark mark = board.get(i);
            buttons[i].setText(mark == null ? "" : mark.toString());
            buttons[i].setForeground(mark == Mark.X ? Color.BLUE : Color.RED);
            buttons[i].setBackground(Color.WHITE);
        }

        int[] line = board.winningLine();
        if (line != null) {
            for (int cell : line) {
                buttons[cell].setBackground(Color.YELLOW);
            }
        }

        statusLabel.setText(getStatusText());
        scoreLabel.setText("X wins: " + xWins + "    O wins: " + oWins + "    Draws: " + draws);
    }

    private String getStatusText() {
        Mark winner = board.winner();
        if (winner != null) {
            return winner + " wins!";
        }
        if (board.isFull()) {
            return "It's a draw.";
        }
        if (isComputerTurn()) {
            return "Computer is thinking...";
        }
        return turn + "'s turn";
    }
}
