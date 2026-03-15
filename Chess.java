import java.util.ArrayList;
import java.util.Scanner;

class Chess {
    public static void main(String[] args) {

        String turn = "White";
        System.out.println("Welcome to the Chess Game!");
        System.out.println("Capital letters --> White pieces");
        System.out.println("Small letters --> Black pieces");

        Board chessboard = new Board();
        chessboard.printBoard();

        Scanner scanner = new Scanner(System.in);
        // Game Loop
        while (true) {
            System.out.println("It's " + turn + "'s turn.");
            System.out.println("----------------------------");
            // Select Piece Loop
            boolean isPawn = false;
            while (true) {
                System.out.println("Enter the coordinates of the piece you want to move: ");
                String input = scanner.nextLine();
                Move move = new Move(input);
                if (move.exit) {
                    System.out.println("Exiting the game. Goodbye!");
                    scanner.close();
                    return;
                }
                if (!move.valid_format) {
                    System.out.println("Invalid format. Please enter coordinates in the format 'e2'.");
                    continue;
                }

                int x = move.x;
                int y = move.y;

                Piece selectedPiece = chessboard.getPiece(x, y);
                Piece[][] board = chessboard.chessboard;

                if (selectedPiece.type.equals("-")) {
                    System.out.println("There is no piece at " + input);
                    continue;
                }
                if (!selectedPiece.color.equals(turn)) {
                    System.out.println("You can not move " + selectedPiece.color + " pieces.");
                    continue;
                }
                ArrayList<int[]> alllegalMoves = chessboard.allMoves(turn, selectedPiece.legalMoves(board), x, y);
                if (alllegalMoves.isEmpty()) {
                    System.out.println("The piece at " + input + " has no legal moves.");
                    continue;
                }
                System.out.println("Valid piece selected at: " + input + " (" + selectedPiece.type + ").");
                if (selectedPiece.type.equals("P")) {
                    isPawn = true;
                }
                // Select Destination Loop
                while (true) {
                    System.out.println("Enter the coordinates of the destination: ");
                    String toInput = scanner.nextLine();
                    move.setDest(toInput);
                    if (move.exit) {
                        System.out.println("Exiting the game. Goodbye!");
                        scanner.close();
                        return;
                    }
                    if (!move.valid_format) {
                        System.out.println("Invalid format. Please enter coordinates in the format 'e4'.");
                        continue;
                    }
                    int dx = move.nx;
                    int dy = move.ny;
                    boolean isLegal = false;
                    for (int[] lmove : alllegalMoves) {
                        if (lmove[0] == dx && lmove[1] == dy) {
                            isLegal = true;
                            break;
                        }
                    }

                    if (!isLegal) {
                        System.out.println("Invalid move. The piece cannot move to " + toInput);
                        continue;
                    }
                    // Castling check
                    if (selectedPiece.type.equals("K")
                            && (Math.abs(dy - y) == 2 || chessboard.chessboard[dx][dy].type.equals("R"))) {
                        if (dy == 8 || dy == 7) {
                            // Kingside castling
                            chessboard.chessboard[dx][8].hasMoved = true; // Mark the rook as moved

                            chessboard.chessboard[dx][6] = chessboard.chessboard[dx][8]; // Move rook
                            chessboard.chessboard[dx][8] = new Piece(dx, 8, "None", "-"); // Empty the rook's original
                                                                                          // square
                            // Update the rook's position
                            chessboard.chessboard[dx][6].position[0] = dx;
                            chessboard.chessboard[dx][6].position[1] = 6;

                            dy = 7; // New king move for castling
                        } else if (dy == 1 || dy == 3) {
                            // Queenside castling
                            chessboard.chessboard[dx][1].hasMoved = true; // Mark the rook as moved
                            chessboard.chessboard[dx][4] = chessboard.chessboard[dx][1];
                            chessboard.chessboard[dx][1] = new Piece(dx, 1, "None", "-");

                            // Update the rook's position
                            chessboard.chessboard[dx][4].position[0] = dx;
                            chessboard.chessboard[dx][4].position[1] = 4;

                            dy = 3; // New king move for castling
                        }
                    }

                    // Check if he did en passant move
                    if (isPawn && chessboard.EnPassantPiece != null) {
                        if (dx == chessboard.EnPassantPiece.position[0] - 1
                                && dy == chessboard.EnPassantPiece.position[1]
                                && turn.equals("White")) {
                            // Remove the pawn that was captured en passant
                            int el_x = chessboard.EnPassantPiece.position[0];
                            int el_y = chessboard.EnPassantPiece.position[1];
                            chessboard.chessboard[el_x][el_y] = new Piece(el_x, el_y, "None", "-");
                        } else if (dx == chessboard.EnPassantPiece.position[0] + 1
                                && dy == chessboard.EnPassantPiece.position[1] && turn.equals("Black")) {
                            // Remove the pawn that was captured en passant
                            int el_x = chessboard.EnPassantPiece.position[0];
                            int el_y = chessboard.EnPassantPiece.position[1];
                            chessboard.chessboard[el_x][el_y] = new Piece(el_x, el_y, "None", "-");
                        }
                    }

                    // Check if a pawn can be el passanted
                    if (isPawn && Math.abs(dx - x) == 2) {
                        if (chessboard.EnPassantPiece != null) {
                            chessboard.EnPassantPiece.toEnPassant = false;
                        }
                        selectedPiece.toEnPassant = true;
                        chessboard.EnPassantPiece = selectedPiece;
                    } else { // Reset if emeny didn't use el passant or if he used it (in every case the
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

                    if (isPawn) {
                        // Check for promotion
                        if ((turn.equals("White") && dx == 1) || (turn.equals("Black") && dx == 8)) {
                            while (true) {
                                System.out.println("Yout pawn at " + toInput
                                        + " can be promoted! Please enter the piece you want to promote to (Q for Queen, R for Rook, B for Bishop, H for Knight): ");
                                String promonput = scanner.nextLine().toUpperCase();
                                if (promonput.equals("Q") || promonput.equals("R") || promonput.equals("B")
                                        || promonput.equals("H")) {
                                    chessboard.chessboard[dx][dy].type = promonput;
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

            if (turn.equals("White")) {
                turn = "Black";
            } else {
                turn = "White";
            }

            // Check for Check
            if (chessboard.isKingChecked(turn) && !chessboard.hasAnyLegalMoves(turn)) {
                System.out.println(turn + " king checkmated! End of the game.");
                break;
            } else if (!chessboard.hasAnyLegalMoves(turn)) {
                System.out.println(turn + " king has no where to go. Stakemate! End of the game.");
                break;
            } else if (chessboard.isKingChecked(turn)) {
                System.out.println(turn + " king is in check!");
            }

            // Check for Checkmate (king checked and no legal moves for the king)

        }
        // End of Game Loop
        scanner.close();
    }
}
