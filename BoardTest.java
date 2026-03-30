import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    @Test
    public void testBoardInitialization() {
        Board board = new Board();
        assertNotNull(board);
        // # Tests if line 2 is full of white pawns and line 7 full of black pawns. #
        for (int i=1;i<=8;i++) {
            // White Pawns
            assertEquals("P", board.chessboard[7][i].type);
            assertEquals("White", board.chessboard[7][i].color);

            // Black Pawns
            assertEquals("P", board.chessboard[2][i].type);
            assertEquals("Black", board.chessboard[2][i].color);

        }
        // # Tests king position. #

        // White King
        assertEquals("White",board.chessboard[8][5].color);
        assertEquals("K",board.chessboard[8][5].type);

        // Black King
        assertEquals("Black",board.chessboard[1][5].color);
        assertEquals("K",board.chessboard[1][5].type);

        // # Tests queen position. #

        // White queen.
        assertEquals("White",board.chessboard[8][4].color);
        assertEquals("Q",board.chessboard[8][4].type);

        // Black queen.
        assertEquals("Black",board.chessboard[1][4].color);
        assertEquals("Q",board.chessboard[1][4].type);

        // # Tests if board is empty in the middle. #
        assertEquals("-", board.chessboard[5][5].type, "e4 must be empty.");
        assertEquals("None", board.chessboard[5][5].color);

        // # Tests rook position. #
        assertEquals("R", board.chessboard[8][1].type, "a1 must be white rook");
        assertEquals("R", board.chessboard[8][8].type, "h1 must be white rook");
        assertEquals("R", board.chessboard[1][1].type, "a8 must be black rook");
        assertEquals("R", board.chessboard[1][8].type, "h8  must be black rook");
    }

    @Test
    public void testQuickCheckMate() {
        Board board = new Board();

        executeMove(board, "e2", "e4");
        executeMove(board, "e7", "e5");

        executeMove(board, "d1", "h5");
        executeMove(board, "b8", "a6");

        executeMove(board, "f1", "c4");
        executeMove(board, "g8", "f6");

        executeMove(board, "h5", "f7");

        boolean isCheckMate = board.isKingChecked("Black") && !board.hasAnyLegalMoves("Black");
        assertTrue(isCheckMate, "Black must be ckeckmated.");
    }

    // Simulates a move.
    private void executeMove(Board board, String start, String end) {
        Move move = new Move(start);
        move.setDest(end);

        Piece movingPiece = board.chessboard[move.x][move.y];

        // Move the piece
        board.chessboard[move.nx][move.ny] = movingPiece;
        board.chessboard[move.x][move.y] = new Piece(move.x, move.y, "None", "-");

        // Update Piece's Cords
        movingPiece.position[0] = move.nx;
        movingPiece.position[1] = move.ny;
        movingPiece.hasMoved = true;
    }

    @Test
    public void testStalemate() {
        Board board = new Board();

        // Clear Board to simulate Stalemate.
        clearBoard(board);

        // a8 -> Black king
        board.chessboard[1][1] = new Piece(1, 1, "Black", "K");

        // b6 -> White Queen
        board.chessboard[3][2] = new Piece(3, 2, "White", "Q");

        // h1 -> White King
        board.chessboard[8][8] = new Piece(8, 8, "White", "K");

        boolean isStalemate = !board.isKingChecked("Black") && !board.hasAnyLegalMoves("Black");

        assertTrue(isStalemate, "Black must be stalemate.");
    }

    @Test
    // Test a valid castling
    public void tesValidCastling() {

        // Test a valid castling
        Board board = new Board();

        executeMove(board, "e2", "e4");
        executeMove(board, "e7", "e5");

        executeMove(board, "f1", "d3");
        executeMove(board, "c8", "e6");

        executeMove(board, "g1", "f3");
        executeMove(board, "d8", "d6");

        // Castling move
        boolean canCastle = false;
        ArrayList<int[]> allkingMoves = board.allMoves("White", board.chessboard[8][5].legalMoves(board.chessboard), 8, 5);
        for (int[] move : allkingMoves) {
            if (move[0] == 8 && move[1] == 8) {
                canCastle = true;
                break;
            }
        }
        assertTrue(canCastle, "White king must be able to castle kingside.");
    }

    @Test
    // Test an invalid castling while an enemy piece is aiming.
    public void testInvalidCastling() {
        Board board = new Board();
        executeMove(board, "e2", "e4");
        executeMove(board, "e7", "e5");

        executeMove(board, "g1", "h3");
        executeMove(board, "f8", "c5");

        executeMove(board, "f1", "d3");
        executeMove(board, "c5", "f2");

        // Castling move
        boolean canCastle = false;
        ArrayList<int[]> allkingMoves = board.allMoves("White", board.chessboard[8][5].legalMoves(board.chessboard), 8, 5);
        for (int[] move : allkingMoves) {
            if (move[0] == 8 && move[1] == 8) {
                canCastle = true;
                break;
            }
        }
        assertFalse(canCastle, "White king must not be able to castle kingside.");

    }

    @Test
    // Test en passant move
    public void testEnPassant() {
        Board board = new Board();
        executeMove(board, "e2", "e4");
        executeMove(board, "a7", "a6");
        executeMove(board, "e4", "e5");
        executeMove(board, "d7", "d5");
        // En passant move
        boolean canEnPassant = false;
        ArrayList<int[]> allPawnMoves = board.allMoves("White", board.chessboard[4][5].legalMoves(board.chessboard), 4, 5);
        for (int[] move : allPawnMoves) {
            if (move[0] == 3 && move[1] == 4) {
                canEnPassant = true;
                break;
            }
        }
        assertTrue(canEnPassant, "White Pawn must be able to En Passant.");
    }

    // Clears the board (for Stalemate test)
    private void clearBoard(Board board) {
        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= 8; j++) {
                board.chessboard[i][j] = new Piece(i, j, "None", "-");
            }
        }
    }
}