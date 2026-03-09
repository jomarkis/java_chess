import java.util.ArrayList;

public class Board {

    Piece[][] chessboard = new Piece[10][10];

    Piece toEnPassant = null;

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
        for (int i = 1; i < 9; i++) {
            chessboard[0][i] = new Piece(0, i, "None", letters[i - 1]);
            chessboard[9][i] = new Piece(9, i, "None", letters[i - 1]);

        }
        for (int i = 1; i < 9; i++) {
            chessboard[i][0] = new Piece(i, 0, "None", nums[i - 1]);
            chessboard[i][9] = new Piece(i, 9, "None", nums[i - 1]);
        }

        String[] pieces_letters = { "R", "H", "B", "Q", "K", "B", "H", "R" };
        for (int i = 0; i < 8; i++) {
            // Τα Μαύρα πάνε πάνω (γραμμές 1 και 2)
            chessboard[1][i + 1] = new Piece(1, i + 1, "Black", pieces_letters[i]);
            chessboard[2][i + 1] = new Piece(2, i + 1, "Black", "P");

            // Τα Λευκά πάνε κάτω (γραμμές 8 και 7)
            chessboard[8][i + 1] = new Piece(8, i + 1, "White", pieces_letters[i]);
            chessboard[7][i + 1] = new Piece(7, i + 1, "White", "P");
        }

    }

    void printBoard() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                System.out.print(chessboard[i][j].piecesToChar() + " ");
            }
            System.out.println();
        }
    }

    public Piece getPiece(int x, int y) {
        return this.chessboard[x][y];
    }

    boolean isSquareChecked(int x, int y, String color) {
        for (int i = 1; i < 9; i++) {
            for (int j = 1; j < 9; j++) {
                if (!chessboard[i][j].type.equals("-") && !chessboard[i][j].color.equals(color)) {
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
        for (int i = 1; i < 9; i++) {
            for (int j = 1; j < 9; j++) {
                if (chessboard[i][j].type.equals("K") && chessboard[i][j].color.equals(color)) {
                    king_x = i;
                    king_y = j;
                    king_found = true;
                    break;
                }
            }
            if (king_found) {
                break;
            }
        }
        return isSquareChecked(king_x, king_y, color);
    }

    ArrayList<int[]> allMoves(String color, ArrayList<int[]> legalmoves, int startx, int starty) {
        ArrayList<int[]> allLegalMoves = new ArrayList<int[]>();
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

        for (int[] move : legalmoves) {
            int x = move[0];
            int y = move[1];

            Piece temp = chessboard[x][y];

            chessboard[x][y] = chessboard[startx][starty];
            chessboard[startx][starty] = new Piece(startx, starty, "None", "-");

            chessboard[x][y].position[0] = x;
            chessboard[x][y].position[1] = y;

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
    boolean hasAnyLegalMoves(String color) {
        for (int i = 1; i < 9; i++) {
            for (int j = 1; j < 9; j++) {
                if (chessboard[i][j].color.equals(color)
                        && !this.allMoves(color, chessboard[i][j].legalMoves(chessboard), i, j).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }
}
