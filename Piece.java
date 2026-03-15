import java.util.ArrayList;

public class Piece {
    boolean hasMoved = false; // Checks if the piece has moved (for castling and pawn's first move)
    boolean toEnPassant = false; // Checks if the pawn can be captured en passant.
    int[] position = new int[2]; // position[0] -> row (1-8), position[1] -> column (1-8)
    String color; // "White", "Black", or "None" for empty squares or board boundaries
    String type; // A letter for the type of piece (e.g., "P" for Pawn, "R" for Rook, etc.) or
                 // "-" for empty squares or "X" for board boundaries

    // Constructor for the Piece class.
    Piece(int x, int y, String color, String type) {
        this.position[0] = x;
        this.position[1] = y;
        this.color = color;
        this.type = type;
    }

    // This method returns a character representation of the piece for printing the
    // board.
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
        // Get the current position of the piece
        int x = this.position[0];
        int y = this.position[1];

        int stop; // Variable to check for directions that have been blocked by pieces or out of
                  // bounds

        // Initialize arrays to store the potential moves.
        int[] mov_x = new int[piece_mov_x.length];
        int[] mov_y = new int[piece_mov_y.length];
        // Checks moves in all directions until it encounters a piece or goes out of
        // bounds in every direction.
        while (true) {
            // Increase the potential moves in each direction by multiplying the base move
            // by the multiplier (which increases with distance).
            for (int j = 0; j < mov_x.length; j++) {
                mov_x[j] = piece_mov_x[j] * mul[j];
                mov_y[j] = piece_mov_y[j] * mul[j];
            }

            stop = 0; // Reset stop counter for each iteration to check all directions.

            for (int j = 0; j < mov_x.length; j++) {
                // If mul[j] is 0, it means this direction is already blocked.
                if (mul[j] == 0) {
                    stop++; // Update stop counter for blocked direction
                    continue; // Skip this direction
                }
                // Check if the move is out of bounds
                if (x + mov_x[j] < 1 || x + mov_x[j] > 8 || y + mov_y[j] < 1 || y + mov_y[j] > 8) {
                    mul[j] = 0; // Block this direction.
                    stop++; // Update stop counter for out of bounds direction
                    continue; // Skip this direction
                }
                // Check if the square is empty or there is an opponent's piece
                if ((board[x + mov_x[j]][y + mov_y[j]].type.equals("-")
                        || ((board[x + mov_x[j]][y + mov_y[j]].color.equals("White")
                                && this.color.equals("Black"))
                                || (board[x + mov_x[j]][y + mov_y[j]].color.equals("Black")
                                        && this.color.equals("White"))))) {
                    // If this direction is not blocked, add the move to the legal moves list.
                    if (mul[j] != 0) {
                        legalmoves.add(new int[] { x + mov_x[j], y + mov_y[j] });
                    }
                }
                // Check if there is a friendly piece.
                if (!board[x + mov_x[j]][y + mov_y[j]].type.equals("-")) {
                    stop++; // Update stop counter for blocked direction
                    mul[j] = 0; // Block this direction if a piece is encountered
                }

            }
            // If all directions are blocked or out of bounds, stop checking further.
            if (stop >= mov_x.length) {
                break;
            }
            // Check every direction.
            for (int j = 0; j < mov_x.length; j++) {
                // If this direction is not blocked, increase the multiplier to check the next
                // square in this direction.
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
        // Initialize an ArrayList to store the legal moves.
        ArrayList<int[]> legalmoves = new ArrayList<int[]>();

        // Get the current position of the piece
        int x = this.position[0];
        int y = this.position[1];

        // Check each potential move.
        for (int j = 0; j < mov_x.length; j++) {
            // Check if the move is out of bounds
            if (x + mov_x[j] < 1 || x + mov_x[j] > 8 || y + mov_y[j] < 1 || y + mov_y[j] > 8) {
                continue; // Skip this move if it's out of bounds
            }
            // Check if the square is empty or there is an opponent's piece
            if (board[x + mov_x[j]][y + mov_y[j]].type.equals("-")
                    || (board[x + mov_x[j]][y + mov_y[j]].color.equals("White") && this.color.equals("Black"))
                    || (board[x + mov_x[j]][y + mov_y[j]].color.equals("Black") && this.color.equals("White"))) {
                legalmoves.add(new int[] { x + mov_x[j], y + mov_y[j] }); // Add the move to the legal moves list if
                                                                          // it's valid
            }
        }
        return legalmoves;
    }

    // This method should return a list of legal moves for the piece based on its
    // type and position
    ArrayList<int[]> legalMoves(Piece[][] board) {
        // Initialize an ArrayList to store the legal moves.
        ArrayList<int[]> legalmoves = new ArrayList<int[]>();

        // Get the current position of the piece
        int x = this.position[0];
        int y = this.position[1];

        // White pawn
        if (this.type.equals("P") && this.color.equals("White")) {
            // Check if front square is empty.
            if (board[x - 1][y].type.equals("-")) {
                legalmoves.add(new int[] { x - 1, y });
                // Check if the pawn is in its starting position and the square two steps ahead
                // is empty.
                if (x == 7) {
                    if (board[x - 2][y].type.equals("-")) {
                        legalmoves.add(new int[] { x - 2, y });
                    }

                }
            }

            // Check for captures diagonally and add them to legal moves if there is an
            // opponent's piece.
            if (board[x - 1][y - 1].color.equals("Black")) {
                legalmoves.add(new int[] { x - 1, y - 1 });
            }
            if (board[x - 1][y + 1].color.equals("Black")) {
                legalmoves.add(new int[] { x - 1, y + 1 });
            }

            // # En passant for white pawn. #
            // Check if there is a black pawn to the left or right and can be en passanted.
            if (board[x][y - 1].type.equals("P") && board[x][y - 1].color.equals("Black")
                    && board[x][y - 1].toEnPassant) {
                legalmoves.add(new int[] { x - 1, y - 1 });
            }
            if (board[x][y + 1].type.equals("P") && board[x][y + 1].color.equals("Black")
                    && board[x][y + 1].toEnPassant) {
                legalmoves.add(new int[] { x - 1, y + 1 });
            }
        }
        // Same for Black pawn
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
            // Arrays to represent the potential moves of the Knight.
            int[] knightmov_x = { -2, -1, 1, 2, 2, 1, -1, -2 };
            int[] knightmov_y = { 1, 2, 2, 1, -1, -2, -2, -1 };
            legalmoves = legalMoves_HK(board, knightmov_x, knightmov_y);
        }
        // Bishop
        else if (this.type.equals("B")) {
            // Arrays to represent the potential moves of the Bishop.
            int[] bishopmov_x = { -1, -1, 1, 1 };
            int[] bishopmov_y = { -1, 1, -1, 1 };
            int[] mult = { 1, 1, 1, 1 };
            legalmoves = legalMoves_BRQ(board, bishopmov_x, bishopmov_y, mult);
        }
        // Rook
        else if (this.type.equals("R")) {
            // Arrays to represent the potential moves of the Rook.
            int[] rookmov_x = { -1, 0, 1, 0 };
            int[] rookmov_y = { 0, -1, 0, 1 };
            int[] mult = { 1, 1, 1, 1 };
            legalmoves = legalMoves_BRQ(board, rookmov_x, rookmov_y, mult);
        }
        // Queen
        else if (this.type.equals("Q")) {
            // Arrays to represent the potential moves of the Queen.
            int[] queenmov_x = { -1, -1, -1, 0, 1, 1, 1, 0 };
            int[] queenmov_y = { -1, 0, 1, 1, 1, 0, -1, -1 };
            int[] mult = { 1, 1, 1, 1, 1, 1, 1, 1 };
            legalmoves = legalMoves_BRQ(board, queenmov_x, queenmov_y, mult);
        }
        // King
        else if (this.type.equals("K")) {
            // Arrays to represent the potential moves of the King.
            int[] kingmov_x = { -1, -1, -1, 0, 1, 1, 1, 0 };
            int[] kingmov_y = { -1, 0, 1, 1, 1, 0, -1, -1 };
            legalmoves = legalMoves_HK(board, kingmov_x, kingmov_y);
        }
        return legalmoves;
    }
}
