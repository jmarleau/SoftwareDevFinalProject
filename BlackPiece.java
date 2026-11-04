public class BlackPiece {

    private int[][] location = {{}, {}};
    private boolean captured = false;
    private boolean promoted = false;

    public void initializeLocation(int verticalLoc, int horizontalLoc) {
        location[0][0] = verticalLoc;
        location[0][1] = horizontalLoc;
    }

}

