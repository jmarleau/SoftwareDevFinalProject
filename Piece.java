import java.awt.*;

public abstract class Piece {

    private int row;
    private int col;

    private boolean captured = false;
    private boolean promoted = false;

    public void initializeLocation(int verticalLoc, int horizontalLoc) {
        row = verticalLoc;
        col = horizontalLoc;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void updateLocation(int newRow, int newCol) {
        row = newRow;
        col = newCol;
    }

    public static Piece getPieceAt(int row, int col) {
    for (Piece p : Checkers.pieces) {
        if (!p.isCaptured() && p.getRow() == row && p.getCol() == col) {
            return p;
        }
    }
    return null; // square is empty
    }

    public void setCaptured() {
        captured = true;
    }

    public void setPromoted() {
        promoted = true;
    }

    public boolean isCaptured() {
        return captured;
    }

    public boolean isPromoted() {
        return promoted;
    }

    public abstract Color getColor();
    public abstract int getForwardDirection();
}