import java.util.Arrays;

public class Move {
    boolean exit = false;
    boolean valid_format = false;
    int x;
    int y;
    int nx;
    int ny;

    void convertToCoordinates(String s, boolean toMove) {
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
            int b = s.charAt(0) - 'a' + 1; // Στήλη (γράμμα)
            int a = 9 - (s.charAt(1) - '0');
            if (toMove) {
                this.nx = a;
                this.ny = b;
            } else {
                this.x = a;
                this.y = b;
            }
        }

    }

    Move(String s) {
        convertToCoordinates(s, false);
    }

    void setDest(String s) {
        this.valid_format = false;
        convertToCoordinates(s, true);
    }
}