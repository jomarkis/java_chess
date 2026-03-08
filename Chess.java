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
                System.out.println("Valid piece selected at: " + input);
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
                    // Move the piece
                    chessboard.chessboard[dx][dy] = selectedPiece;
                    chessboard.chessboard[x][y] = new Piece(x, y, "None", "-");
                    chessboard.chessboard[dx][dy].position[0] = dx;
                    chessboard.chessboard[dx][dy].position[1] = dy;
                    chessboard.printBoard();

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

    }
}
