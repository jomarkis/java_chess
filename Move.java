import java.util.Arrays;

public class Move {
    boolean exit = false; // Checks if the user wants to exit the game
    boolean valid_format = false; // Checks if the move format is valid (e.g., "e2" for the starting position and
                                  // "e4" for the destination)
    int x; // Starting position row (1-8)
    int y; // Starting position column (1-8)
    int nx; // Destination position row (1-8)
    int ny; // Destination position column (1-8)

    // This method converts the user input (e.g., "e2" or "e4") into board
    // coordinates (x, y) if toMove is false
    // and (nx, ny) if toMove is true.
    void convertToCoordinates(String s, boolean toMove) {
        Character[] nums = { '1', '2', '3', '4', '5', '6', '7', '8' };
        Character[] letters = { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h' };
        // Check if the user wants to exit the game
        if (s.equals("exit")) {
            this.exit = true;
            return;
        }

        // Check if the input format is valid (e.g., "e2" or "e4")

        // Check if the length of the input is 2.
        // First character -> should be a letter from 'a' to 'h' (representing columns).
        // Second character -> should be a number from '1' to '8' (representing rows).
        if (s.length() == 2
                && Arrays.asList(letters).contains(s.charAt(0)) // Check if the first character is a valid letter (a-h).
                && Arrays.asList(nums).contains(s.charAt(1))) { // Check if the second character is a valid number
                                                                // (1-8).

            this.valid_format = true;
            int b = s.charAt(0) - 'a' + 1; // Column (letter)
            int a = 9 - (s.charAt(1) - '0'); // Row (number)

            // If toMove is true, set the destination coordinates (nx, ny).
            if (toMove) {
                this.nx = a;
                this.ny = b;
            } else { // If toMove is false, set the starting coordinates (x, y).
                this.x = a;
                this.y = b;
            }
        }

    }

    // Constructor for the Move class, which takes a string input (e.g., "e2") and
    // converts it to starting coordinates (x, y).
    Move(String s) {
        convertToCoordinates(s, false);
    }

    // This method sets the destination coordinates (nx, ny).
    void setDest(String s) {
        this.valid_format = false;
        convertToCoordinates(s, true);
    }
}