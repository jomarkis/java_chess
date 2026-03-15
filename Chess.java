import java.util.ArrayList;
import java.util.Scanner;

class Chess {
    public static void main(String[] args) {

        // Initialize the game starting with White's turn.
        String turn = "White";
        System.out.println("Welcome to the Chess Game!");
        System.out.println("Capital letters --> White pieces");
        System.out.println("Small letters --> Black pieces");

        // Initialize the chessboard and print it to the console.
        Board chessboard = new Board();
        chessboard.printBoard();

        Scanner scanner = new Scanner(System.in);

        // #### Main Game Loop. ####
        // The game continues until a checkmate, stalemate, or the
        // player decides to exit.
        while (true) {
            // Print the current player's turn.
            System.out.println("It's " + turn + "'s turn.");
            System.out.println("----------------------------");
            // #### Select Piece Loop. ####
            // The player is prompted to select a piece to move. The loop
            // continues until a valid piece is selected (a piece that belongs to the
            // current player and has legal moves). The player can also choose to exit the
            // game by entering "exit".
            boolean isPawn = false;
            while (true) {
                // Coordinates input for the piece selection.
                System.out.println("Enter the coordinates of the piece you want to move: ");
                String input = scanner.nextLine();
                Move move = new Move(input);

                // ### Checking formation ###

                // Check if the player wants to exit the game
                if (move.exit) {
                    System.out.println("Exiting the game. Goodbye!");
                    scanner.close();
                    return;
                }
                // Check if the input format is valid (e.g., "e2"). If not, prompt the user to
                // enter a valid format.
                if (!move.valid_format) {
                    System.out.println("Invalid format. Please enter coordinates in the format 'e2'.");
                    continue;
                }

                // Get the x and y coordinates from the move object
                int x = move.x;
                int y = move.y;
                // Get the piece at (x,y)
                Piece selectedPiece = chessboard.getPiece(x, y);
                // Get board
                Piece[][] board = chessboard.chessboard;

                // ### Checking if the selected piece is valid. ###

                // Check if there is a piece at the selected coordinates.
                if (selectedPiece.type.equals("-")) {
                    System.out.println("There is no piece at " + input);
                    continue;
                }
                // Check if the piece belongs to the current player.
                if (!selectedPiece.color.equals(turn)) {
                    System.out.println("You can not move " + selectedPiece.color + " pieces.");
                    continue;
                }
                // Check if the selected piece has any legal moves.
                ArrayList<int[]> alllegalMoves = chessboard.allMoves(turn, selectedPiece.legalMoves(board), x, y);
                if (alllegalMoves.isEmpty()) {
                    System.out.println("The piece at " + input + " has no legal moves.");
                    continue;
                }
                // If all checks are passed, the piece is valid and we can break out of the
                // selection loop.
                System.out.println("Valid piece selected at: " + input + " (" + selectedPiece.type + ").");

                // Check if the selected piece is a pawn (for en passant and promotion purposes)
                if (selectedPiece.type.equals("P")) {
                    isPawn = true;
                }

                // #### Select Destination Loop. ####
                // The player is prompted to select a destination square for the selected piece.
                // The loop continues until a valid destination is selected (a square that is a
                // legal move for the piece and does not put the king in check). The player can
                // also choose to exit the game by
                // entering "exit".
                while (true) {
                    // Coordinates input for the destination selection.
                    System.out.println("Enter the coordinates of the destination: ");
                    String toInput = scanner.nextLine();
                    move.setDest(toInput);

                    // ### Checking formation ###

                    // Check if the player wants to exit the game
                    if (move.exit) {
                        System.out.println("Exiting the game. Goodbye!");
                        scanner.close();
                        return;
                    }
                    // Check if the input format is valid (e.g., "e4").
                    if (!move.valid_format) {
                        System.out.println("Invalid format. Please enter coordinates in the format 'e4'.");
                        continue;
                    }

                    // ### Checking if the selected destination is valid. ###

                    // Get the destination coordinates from the move object
                    int dx = move.nx;
                    int dy = move.ny;

                    boolean isLegal = false;

                    // Check every legal move for the selected piece.
                    for (int[] lmove : alllegalMoves) {
                        // If the destination matches one of the legal moves, it's a valid move.
                        if (lmove[0] == dx && lmove[1] == dy) {
                            isLegal = true;
                            break;
                        }
                    }
                    // If the move is not legal, prompt the user to enter a valid destination.
                    if (!isLegal) {
                        System.out.println("Invalid move. The piece cannot move to " + toInput);
                        continue;
                    }

                    // ## Castling check ##

                    // Check if the piece is a king and if the move is a castling move (moving two
                    // squares horizontally or moving towards a rook).
                    if (selectedPiece.type.equals("K")
                            && (Math.abs(dy - y) == 2 || chessboard.chessboard[dx][dy].type.equals("R"))) {
                        // Kingside castling
                        if (dy == 8 || dy == 7) {
                            chessboard.chessboard[dx][8].hasMoved = true; // Mark the rook as moved

                            chessboard.chessboard[dx][6] = chessboard.chessboard[dx][8]; // Move rook
                            chessboard.chessboard[dx][8] = new Piece(dx, 8, "None", "-"); // Empty the rook's original
                                                                                          // square
                            // Update the rook's position
                            chessboard.chessboard[dx][6].position[0] = dx;
                            chessboard.chessboard[dx][6].position[1] = 6;

                            dy = 7; // New king move for castling
                        }
                        // Queenside castling
                        else if (dy == 1 || dy == 3) {

                            chessboard.chessboard[dx][1].hasMoved = true; // Mark the rook as moved

                            chessboard.chessboard[dx][4] = chessboard.chessboard[dx][1]; // Move rook
                            chessboard.chessboard[dx][1] = new Piece(dx, 1, "None", "-"); // Empty the rook's original
                                                                                          // square

                            // Update the rook's position
                            chessboard.chessboard[dx][4].position[0] = dx;
                            chessboard.chessboard[dx][4].position[1] = 4;

                            dy = 3; // New king move for castling
                        }
                    }

                    // ## En Passant. ##

                    // # Check if it is an en passant capture. #

                    // Check if the moving piece is a pawn and there is an en passant piece
                    // available.
                    if (isPawn && chessboard.EnPassantPiece != null) {

                        // Check if the move is an en passant capture (moving diagonally to the square
                        // behind the opponent's pawn).

                        // White pawn capturing en passant
                        if (dx == chessboard.EnPassantPiece.position[0] - 1
                                && dy == chessboard.EnPassantPiece.position[1]
                                && turn.equals("White")) {
                            // Remove the pawn that was captured en passant
                            int el_x = chessboard.EnPassantPiece.position[0];
                            int el_y = chessboard.EnPassantPiece.position[1];
                            chessboard.chessboard[el_x][el_y] = new Piece(el_x, el_y, "None", "-");
                        }
                        // Black pawn capturing en passant
                        else if (dx == chessboard.EnPassantPiece.position[0] + 1
                                && dy == chessboard.EnPassantPiece.position[1] && turn.equals("Black")) {
                            // Remove the pawn that was captured en passant
                            int el_x = chessboard.EnPassantPiece.position[0];
                            int el_y = chessboard.EnPassantPiece.position[1];
                            chessboard.chessboard[el_x][el_y] = new Piece(el_x, el_y, "None", "-");
                        }
                    }

                    // # Check if the move creates an en passant opportunity for the opponent. #

                    // Check if a pawn can be en passanted
                    if (isPawn && Math.abs(dx - x) == 2) {
                        if (chessboard.EnPassantPiece != null) {
                            chessboard.EnPassantPiece.toEnPassant = false;
                        }
                        selectedPiece.toEnPassant = true;
                        chessboard.EnPassantPiece = selectedPiece;
                    } else { // Reset if enemy didn't use en passant or if he used it (in every case the
                             // toEnPassant should be reset after the opponent's move)
                        if (chessboard.EnPassantPiece != null) {
                            chessboard.EnPassantPiece.toEnPassant = false;
                        }
                        chessboard.EnPassantPiece = null;
                    }

                    // Move the piece
                    selectedPiece.hasMoved = true;
                    chessboard.chessboard[dx][dy] = selectedPiece;
                    chessboard.chessboard[x][y] = new Piece(x, y, "None", "-");
                    chessboard.chessboard[dx][dy].position[0] = dx;
                    chessboard.chessboard[dx][dy].position[1] = dy;
                    chessboard.printBoard();

                    // ## Pawn Promotion. ##

                    // Check if the moved piece is a pawn.
                    if (isPawn) {
                        // Check if the pawn has reached the opposite end of the board.
                        if ((turn.equals("White") && dx == 1) || (turn.equals("Black") && dx == 8)) {
                            // # Promoted piece selection loop. #
                            while (true) {
                                System.out.println("Your pawn at " + toInput
                                        + " can be promoted! Please enter the piece you want to promote to (Q for Queen, R for Rook, B for Bishop, H for Knight): ");
                                String promoinput = scanner.nextLine().toUpperCase();
                                if (promoinput.equals("Q") || promoinput.equals("R") || promoinput.equals("B")
                                        || promoinput.equals("H")) {
                                    chessboard.chessboard[dx][dy].type = promoinput;
                                    chessboard.printBoard();
                                    break;
                                } else {
                                    System.out.println("Invalid input. Please enter Q, R, B, or H.");
                                }
                            }
                        }
                    }

                    break;
                }
                // End of Destination Loop
                break;
            }
            // End of Piece Selection Loop

            // Turn Switching
            if (turn.equals("White")) {
                turn = "Black";
            } else {
                turn = "White";
            }

            // Check for Checkmate (king is checked and has no legal moves for the king)
            if (chessboard.isKingChecked(turn) && !chessboard.hasAnyLegalMoves(turn)) {
                System.out.println(turn + " king checkmated! End of the game.");
                break;
            }
            // Check for Stalemate (king not checked but no legal moves)
            else if (!chessboard.hasAnyLegalMoves(turn)) {
                System.out.println(turn + " king has no where to go. Stalemate! End of the game.");
                break;
            }
            // Check for Check (king is checked but has legal moves)
            else if (chessboard.isKingChecked(turn)) {
                System.out.println(turn + " king is in check!");
            }
        }
        // End of Game Loop
        scanner.close();
    }
}
