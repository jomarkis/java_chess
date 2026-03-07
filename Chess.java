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
        while (true) {
            System.out.println("It's " + turn + "'s turn.");
            System.out.println("----------------------------");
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
                if (selectedPiece.legalMoves(board).isEmpty()) {
                    System.out.println("The piece at " + input + " has no legal moves.");
                    continue;
                }
            }

        }

    }
}
