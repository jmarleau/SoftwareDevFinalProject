import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


// Link to Canva Presentation https://canva.link/rp3ddcxtgod63vd

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> { // All java swing GUI components heavily assisted by Claude
            JFrame frame = new JFrame("Checkers");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);

            ChessBoard board = new ChessBoard();
            TurnIndicator turnIndicator = new TurnIndicator(board);
            PauseButton pauseButton = new PauseButton();
            Runnable resume = () -> frame.getGlassPane().setVisible(false);
            Runnable quit = () -> System.exit(0);
            Runnable restart = () -> {
                board.restartGame();
                turnIndicator.setVisible(true);
                pauseButton.setEnabled(true);
                resume.run();
            };

            MenuOverlay startMenu = new MenuOverlay("CHECKERS", null);
            JTextField player1 = startMenu.addNameField("Player 1", "Player 1", "black");
            JTextField player2 = startMenu.addNameField("Player 2", "Player 2", "red");
            player1.setToolTipText("Black pieces");
            player2.setToolTipText("Red pieces");
            startMenu.addButton("Start Game", () -> {
                board.setPlayerNames(player1.getText(), player2.getText());
                resume.run();
            });
            startMenu.addButton("Exit Game", quit);

            MenuOverlay pauseMenu = new MenuOverlay("PAUSED", null);
            pauseMenu.addButton("Continue", resume);
            pauseMenu.addButton("Restart", restart);
            pauseMenu.addButton("Quit", quit);

            pauseButton.addActionListener(e -> {
                frame.setGlassPane(pauseMenu);
                pauseMenu.setVisible(true);
            });

            board.setOnGameOver(winner -> {
                turnIndicator.setVisible(false);
                pauseButton.setEnabled(false);
                EndMenu endMenu = new EndMenu(board, winner, restart, () -> {
                    board.restartGame();
                    turnIndicator.setVisible(true);
                    pauseButton.setEnabled(true);
                    frame.setGlassPane(startMenu);
                    startMenu.setVisible(true);
                });
                frame.setGlassPane(endMenu);
                endMenu.setVisible(true);
            });

            // Keep the pause button above the board so it never covers a piece.
            JPanel toolbar = new JPanel(new BorderLayout());
            toolbar.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
            toolbar.setBackground(new Color(24, 24, 24));
            toolbar.add(turnIndicator, BorderLayout.WEST);
            toolbar.add(pauseButton, BorderLayout.EAST);
            frame.add(toolbar, BorderLayout.NORTH);
            frame.add(board, BorderLayout.CENTER);
            frame.setGlassPane(startMenu);
            startMenu.setVisible(true);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

class MenuOverlay extends JPanel {
    private final JPanel content = new JPanel(new GridLayout(0, 1, 0, 15));
    private JPanel nameFields;

    public MenuOverlay(String title, String subtitle) {
        setOpaque(false);
        setLayout(new GridBagLayout());
        // The overlay consumes mouse clicks while a menu is open.
        addMouseListener(new MouseAdapter() {
        });
        content.setOpaque(false);
        content.setPreferredSize(new Dimension(300, 350));
        content.add(createLabel("SoftDev", 20));
        content.add(createLabel(title, 48));
        if (subtitle != null)
            content.add(createLabel(subtitle, 18));
        add(content);
    }

    public void addButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.setFont(new Font(Font.DIALOG, Font.PLAIN, 20));
        button.addActionListener(e -> action.run());
        content.add(button);
    }

    public JTextField addNameField(String label, String defaultName, String color) {
        if (nameFields == null) {
            nameFields = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
            nameFields.setOpaque(false);
            content.add(nameFields);
        }
        JTextField field = new JTextField(defaultName);
        field.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        field.setHorizontalAlignment(JTextField.CENTER);
        int width = field.getFontMetrics(field.getFont()).stringWidth(defaultName) + 24;
        field.setPreferredSize(new Dimension(width, 26));
        field.getAccessibleContext().setAccessibleName(label);
        JPanel column = new JPanel(new BorderLayout());
        column.setOpaque(false);
        column.add(createLabel(label, 14), BorderLayout.NORTH);
        column.add(field, BorderLayout.CENTER);
        column.add(createLabel("(" + color + ")", 12), BorderLayout.SOUTH);
        nameFields.add(column);
        return field;
    }

    private JLabel createLabel(String text, int size) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font(Font.DIALOG, Font.PLAIN, size));
        label.setForeground(Color.WHITE);
        return label;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRect(0, 0, getWidth(), getHeight());
    }
}

class EndMenu extends JPanel {
    public EndMenu(ChessBoard board, String winner, Runnable onRestart, Runnable onMainMenu) {
        setOpaque(false);
        setLayout(new GridBagLayout());
        // Center on the board, excluding the toolbar above it.
        setBorder(BorderFactory.createEmptyBorder(board.getY(), 0, 0, 0));
        addMouseListener(new MouseAdapter() {});

        JPanel card = new JPanel(new GridLayout(3, 1, 0, 15)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(0, 0, 0, 180));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(340, 230));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel(winner + " Wins!", SwingConstants.CENTER);
        title.setFont(new Font(Font.DIALOG, Font.PLAIN, 32));
        int textWidth = title.getFontMetrics(title.getFont()).stringWidth(title.getText());
        if (textWidth > 300) {
            title.setFont(title.getFont().deriveFont(Math.max(16f, 32f * 300 / textWidth)));
        }
        title.setToolTipText(winner + " Wins!");
        title.setForeground(Color.WHITE);
        card.add(title);
        card.add(createButton("Restart", onRestart));
        card.add(createButton("Main Menu", onMainMenu));
        add(card);
    }

    private JButton createButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.setFont(new Font(Font.DIALOG, Font.PLAIN, 20));
        button.addActionListener(e -> action.run());
        return button;
    }
}

class TurnIndicator extends JPanel {
    private final ChessBoard board;

    public TurnIndicator(ChessBoard board) {
        this.board = board;
        setOpaque(false);
        setPreferredSize(new Dimension(40, 40));
        board.addPropertyChangeListener("blackTurn", e -> updateTurn());
        updateTurn();
    }

    private void updateTurn() {
        String turn = board.isBlackTurn() ? "Black's turn" : "Red's turn";
        setToolTipText(turn);
        getAccessibleContext().setAccessibleName(turn);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int x = (getWidth() - 24) / 2, y = (getHeight() - 24) / 2;
        g2.setColor(board.isBlackTurn() ? Color.BLACK : Color.RED);
        g2.fillOval(x, y, 24, 24);
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(2));
        g2.drawOval(x, y, 24, 24);
        g2.dispose();
    }
}

class PauseButton extends JButton {
    public PauseButton() {
        setPreferredSize(new Dimension(40, 40));
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusable(false);
        setToolTipText("Pause Game");
        getAccessibleContext().setAccessibleName("Pause Game");
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getModel().isRollover() ? new Color(90, 90, 90) : new Color(55, 55, 55));
        g2.fillOval(0, 0, getWidth(), getHeight());
        g2.setColor(isEnabled() ? Color.WHITE : Color.GRAY);
        int x = getWidth() / 2, y = getHeight() / 2;
        g2.fillRoundRect(x - 8, y - 9, 5, 18, 2, 2);
        g2.fillRoundRect(x + 3, y - 9, 5, 18, 2, 2);
        g2.dispose();
    }

    @Override
    public boolean contains(int x, int y) {
        double dx = x - getWidth() / 2.0, dy = y - getHeight() / 2.0;
        return dx * dx + dy * dy <= getWidth() * getWidth() / 4.0;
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
    private boolean gameOver = false;
    private String blackPlayerName = "Player 1";
    private String redPlayerName = "Player 2";
    private java.util.function.Consumer<String> onGameOver;
        
    private int chainRow = -1;   // the piece that must keep jumping
    public ChessBoard() {
        
        setPreferredSize(new Dimension(SIZE * SQUARE, SIZE * SQUARE));

        addMouseListener(new MouseAdapter() {

            @Override

            public void mousePressed(MouseEvent e) {
                if (gameOver) return;
                handleClick(e.getY() / SQUARE, e.getX() / SQUARE);
            }
        });
        
    }

    public void setPlayerNames(String player1, String player2) {
        blackPlayerName = player1.strip().isEmpty() ? "Player 1" : player1.strip();
        redPlayerName = player2.strip().isEmpty() ? "Player 2" : player2.strip();
    }

    public void setOnGameOver(java.util.function.Consumer<String> onGameOver) {
        this.onGameOver = onGameOver;
    }

    public boolean isBlackTurn() {
        return blackTurn;
    }

    private void setBlackTurn(boolean blackTurn) {
        boolean previousTurn = this.blackTurn;
        this.blackTurn = blackTurn;
        firePropertyChange("blackTurn", previousTurn, blackTurn);
    }

    public void restartGame() {
        game.reset();
        selectedRow = selectedCol = -1;
        chainRow = -1;
        setBlackTurn(true);
        gameOver = false;
        repaint();
    }

    private void handleClick(int row, int col) {
    if(gameOver) return;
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
        boolean isJump = Math.abs(row - selectedRow) == 2 && Math.abs(col - selectedCol) ==2;
        if (game.movePiece(selectedRow, selectedCol, row, col)) {
            if (isJump && game.mustContinueJump()) {
                // same player moves piece from landing square
                chainRow = row;
                selectedRow = row;
                selectedCol = col;
            } else {
                setBlackTurn(!blackTurn);
                chainRow = -1;
                selectedRow = selectedCol = -1;
                checkWinner();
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

    private void checkWinner() {
        if (!game.hasAnyLegalMove(blackTurn)) {

            String winner = blackTurn ? "Red" : "Black";
            showWinner(winner);
        }
    }

    private void showWinner(String winner) {
        gameOver = true;
        String name = winner.equals("Black") ? blackPlayerName : redPlayerName;
        if (onGameOver != null) onGameOver.accept(name);
    }

}
