import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class Checkers { // entire class structure reformatted for calrity with assistance from Claude

    private boolean mustContinue = false;
    public boolean mustContinueJump() {
        return mustContinue;
    }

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

    // Keep a separate copy so Restart can restore the original piece labels.
    private static final String[][] INITIAL_BOARD = Arrays.stream(board).map(String[]::clone).toArray(String[][]::new);

    public void reset() {
        mustContinue = false;
        pieces.clear();
        for (int row = 0; row < 8; row++) {
            board[row] = INITIAL_BOARD[row].clone();
            for (int col = 0; col < 8; col++) {
                String label = board[row][col];
                if (label.startsWith("r"))
                    pieces.add(red(row, col));
                if (label.startsWith("b"))
                    pieces.add(black(row, col));
            }
        }
    }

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
    mustContinue = false;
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

    String enemyPrefix = currentPiece.toLowerCase().startsWith("r") ? "b" : "r";
    int rowDiff = endRow - startRow;
    int colDiff = endCol - startCol;

    boolean isKing = Character.isUpperCase(currentPiece.charAt(0));
    int forward = currentPiece.toLowerCase().startsWith("r") ? 1 : -1;

    if (!isKing && Integer.signum(rowDiff) != forward) { // returns an associated value for positive, negative, and zero inputes (found from chat gpt)
        return false; // regular pieces can't move backward
    }

    Piece mover = Piece.getPieceAt(startRow, startCol);

    if (Math.abs(rowDiff) == 1 && Math.abs(colDiff) == 1) { // one square jump
        board[endRow][endCol] = currentPiece;
        board[startRow][startCol] = "  ";
        if (mover != null) mover.updateLocation(endRow, endCol);
        checkPromote(endRow, endCol, mover);
        return true;
    }

    if (Math.abs(rowDiff) == 2 && Math.abs(colDiff) == 2) {
    int midRow = (startRow + endRow) / 2;
    int midCol = (startCol + endCol) / 2;

        if (board[midRow][midCol].toLowerCase().startsWith(enemyPrefix)) {
            Piece jumped = Piece.getPieceAt(midRow, midCol);
            boolean wasKing = Character.isUpperCase(currentPiece.charAt(0));

            board[endRow][endCol] = currentPiece;
            board[startRow][startCol] = "  ";
            board[midRow][midCol] = "  ";
            if (mover != null) mover.updateLocation(endRow, endCol);
            if (jumped != null) jumped.setCaptured();

            checkPromote(endRow, endCol, mover);
            boolean promotedNow = !wasKing && Character.isUpperCase(board[endRow][endCol].charAt(0));

            // a piece that just became a king ends its turn
            mustContinue = !promotedNow && canJump(endRow, endCol);
            return true;
            }
        }
        return false;
    }

    private void checkPromote(int row, int col, Piece mover) {
    String label = board[row][col];
    boolean redReachedEnd = label.startsWith("r") && row == 7;   // red moves down
    boolean blackReachedEnd = label.startsWith("b") && row == 0; // black moves up

    if (redReachedEnd || blackReachedEnd) {
        board[row][col] = label.toUpperCase();
        if (mover != null) mover.setPromoted();
        }
    }


public boolean canJump(int row, int col) {
    String piece = Checkers.board[row][col];
    if (piece.equals("  ") || piece.equals("--")) return false;

    String lower = piece.toLowerCase();
    boolean isKing = Character.isUpperCase(piece.charAt(0));
    String enemy = lower.startsWith("r") ? "b" : "r";
    int forward = lower.startsWith("r") ? 1 : -1;

    for (int dr : new int[]{-1, 1}) {
        if (!isKing && dr != forward) continue;
        for (int dc : new int[]{-1, 1}) {
            int midRow = row + dr, midCol = col + dc;
            int endRow = row + 2 * dr, endCol = col + 2 * dc;

            if (endRow < 0 || endRow >= 8 || endCol < 0 || endCol >= 8) continue;

            if (Checkers.board[midRow][midCol].toLowerCase().startsWith(enemy)
                    && Checkers.board[endRow][endCol].equals("  ")) {
                return true;
            }
        }
    }
    return false;
    }

    public boolean hasAnyPieces(boolean black){
        String prefix = black? "b" :"r";

        for ( int row =0; row<8; row++){
            for(int col =0; col< 8 ; col++){
                String piece =board[row][col];

                if(piece != null && piece.toLowerCase().startsWith(prefix)){
                    return true;
                }

            }
        }
        return false;
    }
    private  boolean isInside(int row, int col){
        return row>=0 && row<8 && col>=0 && col<8;
    }

    public boolean hasAnyLegalMove(boolean black){
        String myPrefix = black ? "b" :"r";
        String enemyPrefix = black ? "r" : "b";

        for(int row =0; row<8; row++){
            for(int col=0; col<8;col++){
                String piece = board[row][col];

                if(piece ==null || !piece.toLowerCase().startsWith(myPrefix)){
                    continue;
                }
                boolean isKing = Character.isUpperCase(piece.charAt(0));

                int forward = black ? -1: 1;

                int[] directions =isKing ? new int[]{-1,1}:new int[]{forward};

                for(int dr:directions){
                    for(int dc:new int[]{-1,1}){
                        int nextRow =row+dr;
                        int nextCol =col+dc;

                        if(isInside(nextRow,nextCol)&&board[nextRow][nextCol].equals("  ")){
                            return true;
                        }

                        int midRow =row +dr;
                        int midCol =col +dc;

                        int jumpRow = row+2*dr;
                        int jumpCol = col+2*dc;

                        if(isInside(jumpRow,jumpCol) && isInside(midRow,midCol) && board[midRow][midCol].toLowerCase().startsWith(enemyPrefix) && board[jumpRow][jumpCol].equals("  ")){
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
