import java.util.ArrayList;

public class Piece {
    boolean hasMoved = false; // Checks if the piece has moved (for castling and pawn's first move)
    boolean toEnPassant = false;
    int[] position = new int[2];
    String color;
    String type;

    Piece(int x, int y, String color, String type) {
        this.position[0] = x;
        this.position[1] = y;
        this.color = color;
        this.type = type;
    }

    char piecesToChar() {
        if (this.color.equals("None")) {
            return this.type.charAt(0);
        } else if (this.color.equals("White")) {
            return Character.toUpperCase(this.type.charAt(0));
        } else if (this.color.equals("Black")) {
            return Character.toLowerCase(this.type.charAt(0));
        }
        return ' ';
    }

    // This method returns the legal moves specific to Bishop, Rook, and Queen
    // pieces (same logic)
    ArrayList<int[]> legalMoves_BRQ(Piece[][] board, int[] piece_mov_x, int[] piece_mov_y, int mul[]) {
        ArrayList<int[]> legalmoves = new ArrayList<int[]>();
        int x = this.position[0];
        int y = this.position[1];
        int stop;
        int[] mov_x = new int[piece_mov_x.length];
        int[] mov_y = new int[piece_mov_y.length];
        while (true) {
            //
            for (int j = 0; j < mov_x.length; j++) {
                mov_x[j] = piece_mov_x[j] * mul[j];
                mov_y[j] = piece_mov_y[j] * mul[j];
            }
            stop = 0;
            for (int j = 0; j < mov_x.length; j++) {
                if (mul[j] == 0) {
                    stop++;
                    continue;
                }
                if (x + mov_x[j] < 1 || x + mov_x[j] > 8 || y + mov_y[j] < 1 || y + mov_y[j] > 8) {
                    mul[j] = 0; // Stop moving in this direction if it goes out of bounds
                    stop++;
                    continue; // Skip moves that go out of bounds
                }
                if ((board[x + mov_x[j]][y + mov_y[j]].type.equals("-")
                        || ((board[x + mov_x[j]][y + mov_y[j]].color.equals("White")
                                && this.color.equals("Black"))
                                || (board[x + mov_x[j]][y + mov_y[j]].color.equals("Black")
                                        && this.color.equals("White"))))) {
                    if (mul[j] != 0) {
                        legalmoves.add(new int[] { x + mov_x[j], y + mov_y[j] });
                    }
                }
                if (!board[x + mov_x[j]][y + mov_y[j]].type.equals("-")) {
                    stop++;
                    mul[j] = 0; // Stop moving in this direction if a piece is encountered
                }

            }
            if (stop >= mov_x.length) {
                break;
            }
            // multi++
            for (int j = 0; j < mov_x.length; j++) {
                if (mul[j] != 0) {
                    mul[j]++;
                }
            }
        }
        return legalmoves;
    }

    // This method returns the legal moves specific to Horse - Knight, King piece
    // (same logic)
    ArrayList<int[]> legalMoves_HK(Piece[][] board, int[] mov_x, int[] mov_y) {
        ArrayList<int[]> legalmoves = new ArrayList<int[]>();
        int x = this.position[0];
        int y = this.position[1];
        for (int j = 0; j < mov_x.length; j++) {
            if (x + mov_x[j] < 1 || x + mov_x[j] > 8 || y + mov_y[j] < 1 || y + mov_y[j] > 8) {
                continue; // Skip moves that go out of bounds
            }
            if (board[x + mov_x[j]][y + mov_y[j]].type.equals("-")
                    || (board[x + mov_x[j]][y + mov_y[j]].color.equals("White") && this.color.equals("Black"))
                    || (board[x + mov_x[j]][y + mov_y[j]].color.equals("Black") && this.color.equals("White"))) {
                legalmoves.add(new int[] { x + mov_x[j], y + mov_y[j] });
            }
        }
        return legalmoves;
    }

    ArrayList<int[]> legalMoves(Piece[][] board) {
        // This method should return a list of legal moves for the piece based on its
        // type and position
        // For now, it returns an empty list as a placeholder
        ArrayList<int[]> legalmoves = new ArrayList<int[]>();
        int x = this.position[0];
        int y = this.position[1];

        // white pawn
        if (this.type.equals("P") && this.color.equals("White")) {
            if (board[x - 1][y].type.equals("-")) {
                legalmoves.add(new int[] { x - 1, y });
                if (x == 7) {
                    if (board[x - 2][y].type.equals("-")) {
                        legalmoves.add(new int[] { x - 2, y });
                    }

                }
            }
            if (board[x - 1][y - 1].color.equals("Black")) {
                legalmoves.add(new int[] { x - 1, y - 1 });
            }
            if (board[x - 1][y + 1].color.equals("Black")) {
                legalmoves.add(new int[] { x - 1, y + 1 });
            }
            // En passant for white pawn
            if (board[x][y - 1].type.equals("P") && board[x][y - 1].color.equals("Black")
                    && board[x][y - 1].toEnPassant) {
                legalmoves.add(new int[] { x - 1, y - 1 });
            }
            if (board[x][y + 1].type.equals("P") && board[x][y + 1].color.equals("Black")
                    && board[x][y + 1].toEnPassant) {
                legalmoves.add(new int[] { x - 1, y + 1 });
            }
        }
        // Black pawn
        else if (this.type.equals("P") && this.color.equals("Black")) {

            if (board[x + 1][y].type.equals("-")) {
                legalmoves.add(new int[] { x + 1, y });
                if (x == 2) {
                    if (board[x + 2][y].type.equals("-")) {
                        legalmoves.add(new int[] { x + 2, y });
                    }

                }
            }
            if (board[x + 1][y - 1].color.equals("White")) {
                legalmoves.add(new int[] { x + 1, y - 1 });
            }
            if (board[x + 1][y + 1].color.equals("White")) {
                legalmoves.add(new int[] { x + 1, y + 1 });
            }
            // En passant for black pawn
            if (board[x][y - 1].type.equals("P") && board[x][y - 1].color.equals("White")
                    && board[x][y - 1].toEnPassant) {
                legalmoves.add(new int[] { x + 1, y - 1 });
            }
            if (board[x][y + 1].type.equals("P") && board[x][y + 1].color.equals("White")
                    && board[x][y + 1].toEnPassant) {
                legalmoves.add(new int[] { x + 1, y + 1 });
            }

        }
        // White and Black Horse - Knight
        else if (this.type.equals("H")) {
            int[] knightmov_x = { -2, -1, 1, 2, 2, 1, -1, -2 };
            int[] knightmov_y = { 1, 2, 2, 1, -1, -2, -2, -1 };
            legalmoves = legalMoves_HK(board, knightmov_x, knightmov_y);
        }
        // Bishop
        else if (this.type.equals("B")) {
            int[] bishopmov_x = { -1, -1, 1, 1 };
            int[] bishopmov_y = { -1, 1, -1, 1 };
            int[] mult = { 1, 1, 1, 1 };
            legalmoves = legalMoves_BRQ(board, bishopmov_x, bishopmov_y, mult);
        }
        // Rook
        else if (this.type.equals("R")) {
            int[] rookmov_x = { -1, 0, 1, 0 };
            int[] rookmov_y = { 0, -1, 0, 1 };
            int[] mult = { 1, 1, 1, 1 };
            legalmoves = legalMoves_BRQ(board, rookmov_x, rookmov_y, mult);
        }
        // Queen
        else if (this.type.equals("Q")) {
            int[] queenmov_x = { -1, -1, -1, 0, 1, 1, 1, 0 };
            int[] queenmov_y = { -1, 0, 1, 1, 1, 0, -1, -1 };
            int[] mult = { 1, 1, 1, 1, 1, 1, 1, 1 };
            legalmoves = legalMoves_BRQ(board, queenmov_x, queenmov_y, mult);
        }
        // King
        else if (this.type.equals("K")) {
            int[] kingmov_x = { -1, -1, -1, 0, 1, 1, 1, 0 };
            int[] kingmov_y = { -1, 0, 1, 1, 1, 0, -1, -1 };
            legalmoves = legalMoves_HK(board, kingmov_x, kingmov_y);
        }
        return legalmoves;
    }
}
