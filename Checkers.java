public class Checkers {

    private RedPiece redPiece1;
    private RedPiece redPiece2;
    private RedPiece redPiece3;
    private RedPiece redPiece4;
    private RedPiece redPiece5;
    private RedPiece redPiece6;
    private RedPiece redPiece7;
    private RedPiece redPiece8;
    private RedPiece redPiece9;
    private RedPiece redPiece0;
    private RedPiece redPiecea;
    private RedPiece redPieceb;

    private BlackPiece blackPiece1;
    private BlackPiece blackPiece2;
    private BlackPiece blackPiece3;
    private BlackPiece blackPiece4;
    private BlackPiece blackPiece5;
    private BlackPiece blackPiece6;
    private BlackPiece blackPiece7;
    private BlackPiece blackPiece8;
    private BlackPiece blackPiece9;
    private BlackPiece blackPiece0;
    private BlackPiece blackPiecea;
    private BlackPiece blackPieceb;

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

    public void setRedStartLocations() {
        RedPiece[] redPieceList = {redPiece1, redPiece2, redPiece3, redPiece4,
                redPiece5, redPiece6, redPiece7, redPiece8,
                redPiece9, redPiece0, redPiecea, redPieceb};
        for (int i = 0; i < 4; i++) {
            redPieceList[i] = new RedPiece();
            redPieceList[i].initializeLocation(0, (2 * i) + 1);
        }
        for (int i = 4; i < 8; i++) {
            redPieceList[i] = new RedPiece();
            redPieceList[i].initializeLocation(0, (2 * i));
        }
        for (int i = 8; i < 12; i++) {
            redPieceList[i] = new RedPiece();
            redPieceList[i].initializeLocation(0, (2 * i) + 1);
        }
    }
    public void setBlackStartLocations() {
        BlackPiece[] blackPieceList = {blackPiece1, blackPiece2, blackPiece3, blackPiece4,
                blackPiece5, blackPiece6, blackPiece7, blackPiece8,
                blackPiece9, blackPiece0, blackPiecea, blackPieceb};
        for (int i = 0; i < 4; i++) {
            blackPieceList[i] = new BlackPiece();
            blackPieceList[i].initializeLocation(5, (2 * i));
        }
        for (int i = 4; i < 8; i++) {
            blackPieceList[i] = new BlackPiece();
            blackPieceList[i].initializeLocation(6, (2 * i)+1);
        }
        for (int i = 8; i < 12; i++) {
            blackPieceList[i] = new BlackPiece();
            blackPieceList[i].initializeLocation(7, (2 * i));
        }
    }


    public static void printBoard() {
        System.out.println("     0      1      2      3      4      5      6      7");
        System.out.println("  +-------------------------------------------------------+");
        System.out.println("0 |  " + board[0][0] + "  |  " + board[0][1] + "  |  " + board[0][2] + "  |  " + board[0][3] + "  |  " + board[0][4] + "  |  " + board[0][5] + "  |  " + board[0][6] + "  |  " + board[0][7] + "  |");
        System.out.println("  +-------------------------------------------------------+");
        System.out.println("1 |  " + board[1][0] + "  |  " + board[1][1] + "  |  " + board[1][2] + "  |  " + board[1][3] + "  |  " + board[1][4] + "  |  " + board[1][5] + "  |  " + board[1][6] + "  |  " + board[1][7] + "  |");
        System.out.println("  +-------------------------------------------------------+");
        System.out.println("2 |  " + board[2][0] + "  |  " + board[2][1] + "  |  " + board[2][2] + "  |  " + board[2][3] + "  |  " + board[2][4] + "  |  " + board[2][5] + "  |  " + board[2][6] + "  |  " + board[2][7] + "  |");
        System.out.println("  +-------------------------------------------------------+");
        System.out.println("3 |  " + board[3][0] + "  |  " + board[3][1] + "  |  " + board[3][2] + "  |  " + board[3][3] + "  |  " + board[3][4] + "  |  " + board[3][5] + "  |  " + board[3][6] + "  |  " + board[3][7] + "  |");
        System.out.println("  +-------------------------------------------------------+");
        System.out.println("4 |  " + board[4][0] + "  |  " + board[4][1] + "  |  " + board[4][2] + "  |  " + board[4][3] + "  |  " + board[4][4] + "  |  " + board[4][5] + "  |  " + board[4][6] + "  |  " + board[4][7] + "  |");
        System.out.println("  +-------------------------------------------------------+");
        System.out.println("5 |  " + board[5][0] + "  |  " + board[5][1] + "  |  " + board[5][2] + "  |  " + board[5][3] + "  |  " + board[5][4] + "  |  " + board[5][5] + "  |  " + board[5][6] + "  |  " + board[5][7] + "  |");
        System.out.println("  +-------------------------------------------------------+");
        System.out.println("6 |  " + board[6][0] + "  |  " + board[6][1] + "  |  " + board[6][2] + "  |  " + board[6][3] + "  |  " + board[6][4] + "  |  " + board[6][5] + "  |  " + board[6][6] + "  |  " + board[6][7] + "  |");
        System.out.println("  +-------------------------------------------------------+");
        System.out.println("7 |  " + board[7][0] + "  |  " + board[7][1] + "  |  " + board[7][2] + "  |  " + board[7][3] + "  |  " + board[7][4] + "  |  " + board[7][5] + "  |  " + board[7][6] + "  |  " + board[7][7] + "  |");
        System.out.println("  +-------------------------------------------------------+");
    }

    public boolean movePiece(int startRow, int startCol, int endRow, int endCol) {
        if (endCol < 0 || endCol >= 8 || endRow < 0 || endRow >=8) {
            return false;
        }
        if(!board[endRow][endCol].equals("  ")){
            return false;
        }
        if(board[startRow][startCol].equals("  ")||board[startRow][startCol].equals("--")){
            return false;
        }
        if(Math.abs(endCol-startCol)!=1){
            return false;
        }
        if(Math.abs(endRow-startRow)!=1){
            return false;
        }


        board[endRow][endCol] = board[startRow][startCol];
        board[startRow][startCol] = "  ";

        return true;
    }
}
