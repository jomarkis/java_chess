public class Piece {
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

}
