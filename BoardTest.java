import org.junit.jupiter.api.Test;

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

}