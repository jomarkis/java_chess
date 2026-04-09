import java.util.ArrayList;

public class Board {

    Piece[][] chessboard = new Piece[10][10];

    Piece EnPassantPiece = null;

    Board() {

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                chessboard[i][j] = new Piece(i, j, "None", "-"); // Initialize the board with empty spaces
            }
        }

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (i == 0 || i == 9 || j == 0 || j == 9) {
                    chessboard[i][j] = new Piece(i, j, "None", "X"); // Border
                }
            }
        }

        String[] nums = { "8", "7", "6", "5", "4", "3", "2", "1" };
        String[] letters = { "a", "b", "c", "d", "e", "f", "g", "h" };

        // Initialize the borders with letters and numbers
        for (int i = 1; i < 9; i++) {
            chessboard[0][i] = new Piece(0, i, "None", letters[i - 1]);
            chessboard[9][i] = new Piece(9, i, "None", letters[i - 1]);

        }
        for (int i = 1; i < 9; i++) {
            chessboard[i][0] = new Piece(i, 0, "None", nums[i - 1]);
            chessboard[i][9] = new Piece(i, 9, "None", nums[i - 1]);
        }

        // Initialize the pieces on the board
        String[] pieces_letters = { "R", "H", "B", "Q", "K", "B", "H", "R" };
        for (int i = 0; i < 8; i++) {
            // Place Black pieces
            chessboard[1][i + 1] = new Piece(1, i + 1, "Black", pieces_letters[i]);
            chessboard[2][i + 1] = new Piece(2, i + 1, "Black", "P");
            // Place White pieces
            chessboard[8][i + 1] = new Piece(8, i + 1, "White", pieces_letters[i]);
            chessboard[7][i + 1] = new Piece(7, i + 1, "White", "P");
        }

    }

    // This method prints the current state of the chessboard to the console.
    void printBoard() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                System.out.print(chessboard[i][j].piecesToChar() + " ");
            }
            System.out.println();
        }
    }

    // Piece getter method to access the piece at a specific position on the board
    public Piece getPiece(int x, int y) {
        return this.chessboard[x][y];
    }

    // This method checks if a specific square (x, y) is under attack by any piece
    // of the opposite color.
    boolean isSquareChecked(int x, int y, String color) {
        // Checks for every piece on the board
        for (int i = 1; i < 9; i++) {
            for (int j = 1; j < 9; j++) {
                // Checks if the piece is not empty and belongs to the opposite color
                if (!chessboard[i][j].type.equals("-") && !chessboard[i][j].color.equals(color)) {
                    // Check if the piece can move to the square (x, y) and attack it
                    for (int[] move : chessboard[i][j].legalMoves(chessboard)) {
                        if (move[0] == x && move[1] == y) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    // This method checks if the king of the given color is in check
    boolean isKingChecked(String color) {
        int king_x = 0;
        int king_y = 0;
        boolean king_found = false;
        // Checks every square to find the king of the given color and get its
        // coordinates
        for (int i = 1; i < 9; i++) {
            for (int j = 1; j < 9; j++) {
                if (chessboard[i][j].type.equals("K") && chessboard[i][j].color.equals(color)) {
                    king_x = i;
                    king_y = j;
                    king_found = true;
                    // Break out of the inner loop once the king is found
                    break;
                }
            }
            // If the king is found, break out of the outer loop as well
            if (king_found) {
                break;
            }
        }
        return isSquareChecked(king_x, king_y, color);
    }

    // This method gets all legal moves for a piece at a given position (startx,
    // starty) and
    // filters them to include only those that do not leave the king in check after
    // the move is made. It also includes castling moves if applicable.
    ArrayList<int[]> allMoves(String color, ArrayList<int[]> legalmoves, int startx, int starty) {

        ArrayList<int[]> allLegalMoves = new ArrayList<int[]>();
        // If there are no legal moves, return an empty list
        if (legalmoves.isEmpty()) {
            return allLegalMoves;
        }
        // Castling
        // Rule 1: King not moved and not in check
        if (chessboard[startx][starty].type.equals("K") && !chessboard[startx][starty].hasMoved
                && !isKingChecked(color)) {
            // Kingside Castling
            if (chessboard[startx][8].type.equals("R") && chessboard[startx][8].color.equals(color) // Rule 2: Rook not
                                                                                                    // moved
                    && !chessboard[startx][8].hasMoved && chessboard[startx][6].type.equals("-") // Rule 3: Empty
                                                                                                 // squares between and
                                                                                                 // not checked
                    && chessboard[startx][7].type.equals("-") && !isSquareChecked(startx, 6, color)
                    && !isSquareChecked(startx, 7, color)) {
                legalmoves.add(new int[] { startx, 8 });
                legalmoves.add(new int[] { startx, 7 });
            }
            // Queenside Castling
            if (chessboard[startx][1].type.equals("R") && chessboard[startx][1].color.equals(color)
                    && !chessboard[startx][1].hasMoved && chessboard[startx][2].type.equals("-")
                    && chessboard[startx][3].type.equals("-") && chessboard[startx][4].type.equals("-")
                    && !isSquareChecked(startx, 3, color) && !isSquareChecked(startx, 4, color)) {
                legalmoves.add(new int[] { startx, 1 });
                legalmoves.add(new int[] { startx, 3 });
            }
        }

        // For each legal move,
        for (int[] move : legalmoves) {

            // Simulate the move on the board
            int x = move[0];
            int y = move[1];

            Piece temp = chessboard[x][y];

            chessboard[x][y] = chessboard[startx][starty];
            chessboard[startx][starty] = new Piece(startx, starty, "None", "-");

            chessboard[x][y].position[0] = x;
            chessboard[x][y].position[1] = y;

            // Check if the move leaves the king in check. If not, add it to the list of all
            // legal moves.
            if (!isKingChecked(color)) {
                allLegalMoves.add(new int[] { x, y });
            }
            chessboard[startx][starty] = chessboard[x][y];
            chessboard[x][y] = temp;

            chessboard[startx][starty].position[0] = startx;
            chessboard[startx][starty].position[1] = starty;

        }
        return allLegalMoves;
    }

    // This method checks if every piece of a given color has legal moves. If not,
    // returns false.
    // This is used to determine if the game is in a checkmate or stalemate state.
    boolean hasAnyLegalMoves(String color) {
        // Checks every piece of the given color on the board
        for (int i = 1; i < 9; i++) {
            for (int j = 1; j < 9; j++) {
                // If the piece belongs to the given color and has legal moves, return true
                if (chessboard[i][j].color.equals(color)
                        && !this.allMoves(color, chessboard[i][j].legalMoves(chessboard), i, j).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void makeMove(Move move, Piece selectedPiece) {
        int x = move.x;
        int y = move.y;

        int dx = move.nx;
        int dy = move.ny;

        boolean isPawn = selectedPiece.type.equals("P");

        String turn = selectedPiece.color;

        // ## Castling check ##

        // Check if the piece is a king and if the move is a castling move (moving two
        // squares horizontally or moving towards a rook).
        if (selectedPiece.type.equals("K")
                && (Math.abs(dy - y) == 2 || this.chessboard[dx][dy].type.equals("R"))) {
            // Kingside castling
            if (dy == 8 || dy == 7) {
                this.chessboard[dx][8].hasMoved = true; // Mark the rook as moved

                this.chessboard[dx][6] = this.chessboard[dx][8]; // Move rook
                this.chessboard[dx][8] = new Piece(dx, 8, "None", "-"); // Empty the rook's original
                // square
                // Update the rook's position
                this.chessboard[dx][6].position[0] = dx;
                this.chessboard[dx][6].position[1] = 6;

                dy = 7; // New king move for castling
            }
            // Queenside castling
            else if (dy == 1 || dy == 3) {

                this.chessboard[dx][1].hasMoved = true; // Mark the rook as moved

                this.chessboard[dx][4] = this.chessboard[dx][1]; // Move rook
                this.chessboard[dx][1] = new Piece(dx, 1, "None", "-"); // Empty the rook's original
                // square

                // Update the rook's position
                this.chessboard[dx][4].position[0] = dx;
                this.chessboard[dx][4].position[1] = 4;

                dy = 3; // New king move for castling
            }
        }

        // ## En Passant. ##

        // # Check if it is an en passant capture. #

        // Check if the moving piece is a pawn and there is an en passant piece
        // available.
        if (isPawn && this.EnPassantPiece != null) {

            // Check if the move is an en passant capture (moving diagonally to the square
            // behind the opponent's pawn).

            // White pawn capturing en passant
            if (dx == this.EnPassantPiece.position[0] - 1
                    && dy == this.EnPassantPiece.position[1]
                    && turn.equals("White")) {
                // Remove the pawn that was captured en passant
                int el_x = this.EnPassantPiece.position[0];
                int el_y = this.EnPassantPiece.position[1];
                this.chessboard[el_x][el_y] = new Piece(el_x, el_y, "None", "-");
            }
            // Black pawn capturing en passant
            else if (dx == this.EnPassantPiece.position[0] + 1
                    && dy == this.EnPassantPiece.position[1] && turn.equals("Black")) {
                // Remove the pawn that was captured en passant
                int el_x = this.EnPassantPiece.position[0];
                int el_y = this.EnPassantPiece.position[1];
                this.chessboard[el_x][el_y] = new Piece(el_x, el_y, "None", "-");
            }
        }

        // # Check if the move creates an en passant opportunity for the opponent. #

        // Check if a pawn can be en passanted
        if (isPawn && Math.abs(dx - x) == 2) {
            if (this.EnPassantPiece != null) {
                this.EnPassantPiece.toEnPassant = false;
            }
            selectedPiece.toEnPassant = true;
            this.EnPassantPiece = selectedPiece;
        } else { // Reset if enemy didn't use en passant or if he used it (in every case the
            // toEnPassant should be reset after the opponent's move)
            if (this.EnPassantPiece != null) {
                this.EnPassantPiece.toEnPassant = false;
            }
            this.EnPassantPiece = null;
        }

        // Move the piece
        selectedPiece.hasMoved = true;
        this.chessboard[dx][dy] = selectedPiece;
        this.chessboard[x][y] = new Piece(x, y, "None", "-");
        this.chessboard[dx][dy].position[0] = dx;
        this.chessboard[dx][dy].position[1] = dy;
    }
}
