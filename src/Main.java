package tictactoe;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/** Starts the application. */
public class Main {
    public static void main(String[] args) {
        // Swing components must be created on the event dispatch thread.
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Tic-Tac-Toe");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new GamePanel());
            frame.pack();
            frame.setMinimumSize(frame.getSize());
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
