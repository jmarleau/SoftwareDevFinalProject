import java.awt.*;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> { // All java swing GUI components heavily assisted by Claude
            JFrame frame = new JFrame("Checkers");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new ChessBoard());
            frame.pack();
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

class ChessBoard extends JPanel {
    private static final int SIZE = 8;
    private static final int SQUARE = 70;

    public ChessBoard() {
        setPreferredSize(new Dimension(SIZE * SQUARE, SIZE * SQUARE));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                g.setColor((row + col) % 2 == 0 ? new Color(255, 0, 0) : new Color(0, 0, 0));
                g.fillRect(col * SQUARE, row * SQUARE, SQUARE, SQUARE);
            }
        }
    }
}