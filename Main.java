import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


// Link to Canva Presentation https://canva.link/rp3ddcxtgod63vd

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

class ChessBoard extends JPanel { // Rendering and input components reviewed and corrected after AI generation
    private static final int SIZE = 8;
    private static final int SQUARE = 70;
    private static final int PADDING = 8;


    private final Checkers game = new Checkers();
    private int selectedRow = -1;
    private int selectedCol = -1;
    private boolean blackTurn = true;
        
    private int chainRow = -1;   // the piece that must keep jumping
    private int chainCol = -1;
    public ChessBoard() {
        
        setPreferredSize(new Dimension(SIZE * SQUARE, SIZE * SQUARE));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleClick(e.getY() / SQUARE, e.getX() / SQUARE);
            }
        });
        
    }

    private void handleClick(int row, int col) {
    if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) return;

    String cell = Checkers.board[row][col];
    String myPrefix = blackTurn ? "b" : "r";
    boolean inChain = chainRow != -1;

    if (!inChain && cell.toLowerCase().startsWith(myPrefix)) {
    selectedRow = row;
    selectedCol = col;
    repaint();
    return;
    }

    if (selectedRow != -1) {
        boolean isJump = Math.abs(row - selectedRow) == 2;
        if (game.movePiece(selectedRow, selectedCol, row, col)) {
            if (isJump && game.mustContinueJump()) {
                // same player moves piece from landing square
                chainRow = row;
                chainCol = col;
                selectedRow = row;
                selectedCol = col;
            } else {
                blackTurn = !blackTurn;
                chainRow = chainCol = -1;
                selectedRow = selectedCol = -1;
            }
        } else if (!inChain) {
            selectedRow = selectedCol = -1; // bad move causes a deselect
        }
        repaint();
        }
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

                if (row == selectedRow && col == selectedCol) {
                g2.setColor(Color.YELLOW);
                g2.drawRect(col * SQUARE + 2, row * SQUARE + 2, SQUARE - 4, SQUARE - 4);
                }

                String cell = Checkers.board[row][col];
                String lower = cell.toLowerCase();

                if (lower.startsWith("r")) {
                    drawPiece(g2, row, col, Color.RED);
                } else if (lower.startsWith("b")) {
                    drawPiece(g2, row, col, Color.BLACK);
                }

                if (Character.isUpperCase(cell.charAt(0))) {
                    g2.setColor(new Color(255, 215, 0));
                    g2.setStroke(new BasicStroke(3));
                    int inset = PADDING + 10;
                    g2.drawOval(col * SQUARE + inset, row * SQUARE + inset, SQUARE - 2 * inset, SQUARE - 2 * inset);
                    g2.setStroke(new BasicStroke(1));
                }
                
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