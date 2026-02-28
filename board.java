public class board {
    pieces[][] chessboard = new pieces[10][10];
    void initializeBoard() {

        for (int i = 0; i < 10; i++)
{
        for (int j = 0; j < 10; j++)
        {
        chessboard[i][j] = new pieces(i,j,"None","-"); // Initialize the board with empty spaces
    }
}

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (i == 0 || i == 9 || j == 0 || j == 9)
                {
                    chessboard[i][j] = new pieces(i,j,"None","X"); // Border
                }
            }
        }
    }
}
