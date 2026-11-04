public class RedPiece {

    private int row;
    private int col;

    private boolean captured = false;
    private boolean promoted = false;

    public void initializeLocation(int verticalLoc, int horizontalLoc) {
        row = verticalLoc;
        col = horizontalLoc;
    }

    public int getRow(){
        return row;
    }

    public int getCol(){
        return col;
    }

    public void updateLocation(int newRow, int newCol){
        row = newRow;
        col = newCol;
    }

    public boolean isCaptured() {
        return captured;
    }

    public boolean isPromoted() {
        return promoted;
    }
}