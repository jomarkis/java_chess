import java.util.Scanner;

class Chess {
    public static void main(String[] args) {
        // Test board
        Board chessboard = new Board();
        chessboard.printBoard();
        // Test move valid fomat
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter your move (e.g., 'e2' or 'exit'): ");
            String input = scanner.nextLine();
            Move move = new Move(input);
            if (move.exit) {
                System.out.println("Exiting the game.");
                break;
            }
            if (move.valid_format) {
                System.out.println("Valid move format: " + input);
                break;
                // Here you can add code to execute the move on the board
            }
        }
        scanner.close();

    }
}
