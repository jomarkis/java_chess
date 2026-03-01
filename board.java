public class Board {

    Piece[][] chessboard = new Piece[10][10];

    Board() {

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                chessboard[i][j] = new Piece(i, j, "None", "-"); // Initialize the board with empty spaces
            }
        }

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (i == 0 || i == 9 || j == 0 || j == 9) {
                    chessboard[i][j] = new Piece(i, j, "None", "X"); // Border
                }
            }
        }
        String[] nums = { "1", "2", "3", "4", "5", "6", "7", "8" };
        String[] letters = { "a", "b", "c", "d", "e", "f", "g", "h" };
        for (int i = 1; i < 9; i++) {
            chessboard[0][i] = new Piece(0, i, "None", letters[i - 1]);
            chessboard[9][i] = new Piece(9, i, "None", letters[i - 1]);

        }
        int n = 7;
        for (int i = 1; i < 9; i++) {
            chessboard[i][0] = new Piece(i, 0, "None", nums[i - 1]);
            chessboard[i][9] = new Piece(i, 9, "None", nums[i - 1]);
            n = n - 2;
        }

        String[] pieces_letters = { "R", "H", "B", "Q", "K", "B", "H", "R" };
        for (int i = 0; i < 8; i++) {
            chessboard[2][i + 1] = new Piece(2, i + 1, "White", "P");
            chessboard[7][i + 1] = new Piece(7, i + 1, "Black", "P");
            chessboard[1][i + 1] = new Piece(1, i + 1, "White", pieces_letters[i]);
            chessboard[8][i + 1] = new Piece(8, i + 1, "Black", pieces_letters[i]);
        }

    }

    void printBoard() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                System.out.print(chessboard[i][j].piecesToChar() + " ");
            }
            System.out.println();
        }
    }
}
