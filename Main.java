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

class ChessBoard extends JPanel { // Rendering components reviewed and modified after AI generation
    private static final int SIZE = 8;
    private static final int SQUARE = 70;
    private static final int PADDING = 8;

    public ChessBoard() {
        setPreferredSize(new Dimension(SIZE * SQUARE, SIZE * SQUARE));
    }

    @Override
    protected void paintComponent(Graphics g) { 
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                g.setColor((row + col) % 2 == 0 ? new Color(210, 0, 0) : new Color(0, 0, 0));
                g.fillRect(col * SQUARE, row * SQUARE, SQUARE, SQUARE);

                String cell = Checkers.board[row][col];
                if (cell.startsWith("r")) {
                    drawPiece(g2, row, col, Color.RED);
                }
                else if (cell.startsWith("b")) {
                    drawPiece(g2, row, col, Color.BLACK);
                }
            }
        }
    }

    private void drawPiece(Graphics2D g2, int row, int col, Color color) {
        int x = col * SQUARE + PADDING;
        int y = row * SQUARE + PADDING;
        int diameter = SQUARE - 2 * PADDING;

        g2.setColor(color);
        g2.fillOval(x, y, diameter, diameter);
        g2.setColor(Color.WHITE);
        g2.drawOval(x, y, diameter, diameter);
    }
}