import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Checkers { // entire class structure reformatted for calrity with assistance from Claude

    public static String[][] board = {
            {"--", "r1", "--", "r2", "--", "r3", "--", "r4"},
            {"r5", "--", "r6", "--", "r7", "--", "r8", "--"},
            {"--", "r9", "--", "r0", "--", "ra", "--", "rb"},
            {"  ", "--", "  ", "--", "  ", "--", "  ", "--"},
            {"--", "  ", "--", "  ", "--", "  ", "--", "  "},
            {"b9", "--", "b0", "--", "ba", "--", "bb", "--"},
            {"--", "b5", "--", "b6", "--", "b7", "--", "b8"},
            {"b1", "--", "b2", "--", "b3", "--", "b4", "--"},
    };


    public static final List<Piece> pieces = new ArrayList<>(Arrays.asList( 
            // Red, row 0
            red(0, 1), red(0, 3), red(0, 5), red(0, 7),
            // Red, row 1
            red(1, 0), red(1, 2), red(1, 4), red(1, 6),
            // Red, row 2
            red(2, 1), red(2, 3), red(2, 5), red(2, 7),

            // Black, row 5
            black(5, 0), black(5, 2), black(5, 4), black(5, 6),
            // Black, row 6
            black(6, 1), black(6, 3), black(6, 5), black(6, 7),
            // Black, row 7
            black(7, 0), black(7, 2), black(7, 4), black(7, 6)
    ));

    private static RedPiece red(int row, int col) {
        RedPiece p = new RedPiece();
        p.initializeLocation(row, col);
        return p;
    }

    private static BlackPiece black(int row, int col) {
        BlackPiece p = new BlackPiece();
        p.initializeLocation(row, col);
        return p;
    }

public boolean movePiece(int startRow, int startCol, int endRow, int endCol) {
    if (startRow < 0 || startRow >= 8 || startCol < 0 || startCol >= 8
            || endRow < 0 || endRow >= 8 || endCol < 0 || endCol >= 8) {
        return false;
    }
    if (!board[endRow][endCol].equals("  ")) {
        return false;
    }

    String currentPiece = board[startRow][startCol];
    if (currentPiece.equals("  ") || currentPiece.equals("--")) {
        return false;
    }

    String enemyPrefix = currentPiece.startsWith("r") ? "b" : "r";
    int rowDiff = endRow - startRow;
    int colDiff = endCol - startCol;

    Piece mover = Piece.getPieceAt(startRow, startCol);

    if (Math.abs(rowDiff) == 1 && Math.abs(colDiff) == 1) {
        board[endRow][endCol] = currentPiece;
        board[startRow][startCol] = "  ";
        if (mover != null) mover.updateLocation(endRow, endCol);
        return true;
    }

    if (Math.abs(rowDiff) == 2 && Math.abs(colDiff) == 2) {
        int midRow = (startRow + endRow) / 2;
        int midCol = (startCol + endCol) / 2;

        if (board[midRow][midCol].startsWith(enemyPrefix)) {
            Piece jumped = Piece.getPieceAt(midRow, midCol);
            board[endRow][endCol] = currentPiece;
            board[startRow][startCol] = "  ";
            board[midRow][midCol] = "  ";
            if (mover != null) mover.updateLocation(endRow, endCol);
            if (jumped != null) jumped.setCaptured();
            return true;
            }
        }

    return false;
    }
}
