import java.util.Arrays;

public class Move {
    boolean exit = false;
    boolean valid_format = false;
    int x;
    int y;
    int nx;
    int ny;

    Move(String s) {
        Character[] nums = { '1', '2', '3', '4', '5', '6', '7', '8' };
        Character[] letters = { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h' };

        if (s.equals("exit")) {
            this.exit = true;
            return;
        }
        if (s.length() == 2
                && Arrays.asList(letters).contains(s.charAt(0))
                && Arrays.asList(nums).contains(s.charAt(1))) {

            this.valid_format = true;
            this.y = s.charAt(0) - 'a' + 1; // Στήλη (γράμμα)
            this.x = s.charAt(1) - '1' + 1; // Σειρά (αριθμός)
        } else {
            System.out.println("Invalid input.");
        }

    }
}