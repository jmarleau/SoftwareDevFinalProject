import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CheckersTest {

    private Checkers game;

    @BeforeEach
    public void setUp() {
        game = new Checkers();
        game.reset();
    }

    @Test
    public void initialBoardHasPiecesForBothSides() {
        assertTrue(game.hasAnyPieces(true), "black should have pieces");
        assertTrue(game.hasAnyPieces(false), "red should have pieces");
        assertTrue(game.hasAnyLegalMove(true), "black should be able to move");
        assertTrue(game.hasAnyLegalMove(false), "red should be able to move");
    }

    @Test
    public void blackCanMoveForward() {
        assertTrue(game.movePiece(5, 0, 4, 1));

        assertEquals("b9", Checkers.board[4][1]);
        assertEquals("  ", Checkers.board[5][0]);
    }

    @Test
    public void redCanMoveForward() {
        assertTrue(game.movePiece(2, 1, 3, 0));

        assertEquals("r9", Checkers.board[3][0]);
        assertEquals("  ", Checkers.board[2][1]);
    }

    @Test
    public void blackCannotMoveBackward() {
        emptyBoard();
        Checkers.board[3][0] = "b1";
        Checkers.board[4][1] = "  ";

        assertFalse(game.movePiece(3, 0, 4, 1));
        assertEquals("b1", Checkers.board[3][0]);
    }

    @Test
    public void captureRemovesTheJumpedPiece() {
        emptyBoard();
        Checkers.board[4][3] = "b1";
        Checkers.board[3][2] = "r1";
        Checkers.board[2][1] = "  ";

        assertTrue(game.movePiece(4, 3, 2, 1));

        assertEquals("b1", Checkers.board[2][1]);
        assertEquals("  ", Checkers.board[3][2]);
        assertEquals("  ", Checkers.board[4][3]);
    }

    @Test
    public void blackManBecomesKingOnLastRow() {
        emptyBoard();
        Checkers.board[1][0] = "b1";
        Checkers.board[0][1] = "  ";

        assertTrue(game.movePiece(1, 0, 0, 1));

        assertEquals("B1", Checkers.board[0][1]);
    }

    @Test
    public void resetRestoresTheStartingBoard() {
        assertTrue(game.movePiece(5, 0, 4, 1));
        game.reset();

        assertEquals("b9", Checkers.board[5][0]);
        assertEquals("  ", Checkers.board[4][1]);
        assertEquals(12, countPieces("r"));
        assertEquals(12, countPieces("b"));
    }

    @Test
    public void emptyBoardHasNoLegalMoves() {
        emptyBoard();

        assertFalse(game.hasAnyPieces(true));
        assertFalse(game.hasAnyPieces(false));
        assertFalse(game.hasAnyLegalMove(true));
        assertFalse(game.hasAnyLegalMove(false));
    }


    private static void emptyBoard() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Checkers.board[row][col] = "  ";
            }
        }
        Checkers.pieces.clear();
    }

    private static int countPieces(String prefix) {
        int count = 0;
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                String piece = Checkers.board[row][col];
                if (piece.toLowerCase().startsWith(prefix)) {
                    count++;
                }
            }
        }
        return count;
    }
}