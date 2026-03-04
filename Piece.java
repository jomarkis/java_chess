import java.util.ArrayList;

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

    ArrayList<int[]> legalMoves(Piece[][] board, Piece piece) {
        // This method should return a list of legal moves for the piece based on its type and position
        // For now, it returns an empty list as a placeholder
        ArrayList<int[]> legalmoves = new ArrayList<int[]>();
        //white pawn
        if (piece.type.equals("P") && piece.color.equals("White"))
{


    if (board[piece.position[0] - 1][piece.position[1]].type.equals("-"))
    {
        legalmoves.add(new int[] { piece.position[0] - 1, piece.position[1] });
    }
    if (board[piece.position[0] - 1][piece.position[1] - 1].type.equals("P") && board[piece.position[0] - 1][piece.position[1] - 1].color.equals("Black"))
    {
        legalmoves.add(new int[] { piece.position[0] - 1, piece.position[1] - 1 });
    }
    if (char.IsLower(board[x - 1, y + 1][0]))
    {
        i++;
        legalmov_x[i] = x - 1;
        legalmov_y[i] = y + 1;
    }

    if (x == 7)
    {
        if (board[x - 2, y] == "-")
        {
            i++;
            legalmov_x[i] = x - 2;
            legalmov_y[i] = y;
        }

    }
}
// Black pawn
else if (board[x, y] == "p")
{


    if (board[x + 1, y] == "-")
    {
        i++;
        legalmov_x[i] = x + 1;
        legalmov_y[i] = y;
        if (x == 2)
        {
            if (board[x + 2, y] == "-")
            {
                i++;
                legalmov_x[i] = x + 2;
                legalmov_y[i] = y;
            }

        }
    }
    if (char.IsUpper(board[x + 1, y - 1][0]))
    {
        i++;
        legalmov_x[i] = x + 1;
        legalmov_y[i] = y - 1;
    }
    if (char.IsUpper(board[x + 1, y + 1][0]))
    {
        i++;
        legalmov_x[i] = x + 1;
        legalmov_y[i] = y + 1;
    }

}
// White and Black Horse - Knight
else if (board[x, y] == "H" || board[x, y] == "h")
{
    int[] knightmov_x = { -2, -1, 1, 2, 2, 1, -1, -2 };
    int[] knightmov_y = { -1, -2, -2, -1, 1, 2, 2, 1 };
    for (int j = 0; j < knightmov_x.Length; j++)
    {
        if (x + knightmov_x[j] < 1 || x + knightmov_x[j] > 8 || y + knightmov_y[j] < 1 || y + knightmov_y[j] > 8)
        {
            continue; // Skip moves that go out of bounds
        }
        if (board[x + knightmov_x[j], y + knightmov_y[j]] == "-" || ((char.IsLower(board[x + knightmov_x[j], y + knightmov_y[j]][0]) && board[x, y] == "H") || (char.IsUpper(board[x + knightmov_x[j], y + knightmov_y[j]][0]) && board[x, y] == "h")))
        {
            i++;
            legalmov_x[i] = x + knightmov_x[j];
            legalmov_y[i] = y + knightmov_y[j];
        }
    }


}
// Bishop 
else if (board[x, y] == "B" || board[x, y] == "b")
{
    int[] bishopmov_x = { -1, -1, 1, 1 };
    int[] bishopmov_y = { -1, 1, -1, 1 };
    int[] mult = { 1, 1, 1, 1 };
    int stop;

    while (true)
    {
        bishopmov_x = new int[] { -1 * mult[0], -1 * mult[1], 1 * mult[2], 1 * mult[3] };
        bishopmov_y = new int[] { -1 * mult[0], 1 * mult[1], -1 * mult[2], 1 * mult[3] };
        stop = 0;

        for (int j = 0; j < bishopmov_x.Length; j++)
        {
            if (x + bishopmov_x[j] < 1 || x + bishopmov_x[j] > 8 || y + bishopmov_y[j] < 1 || y + bishopmov_y[j] > 8)
            {

                stop++;
                continue; // Skip moves that go out of bounds
            }

            if ((board[x + bishopmov_x[j], y + bishopmov_y[j]] == "-" || ((char.IsLower(board[x + bishopmov_x[j], y + bishopmov_y[j]][0]) && board[x, y] == "B") || (char.IsUpper(board[x + bishopmov_x[j], y + bishopmov_y[j]][0]) && board[x, y] == "b"))))
            {
                if (mult[j] != 0)
                {

                    i++;
                    legalmov_x[i] = x + bishopmov_x[j];
                    legalmov_y[i] = y + bishopmov_y[j];
                }


            }
            if (board[x + bishopmov_x[j], y + bishopmov_y[j]] != "-")
            {
                stop++;
                mult[j] = 0; // Stop moving in this direction if a piece is encountered

            }

        }
        if (stop >= 4)
        {
            break;
        }
        // multi++
        for (int j = 0; j < bishopmov_x.Length; j++)
        {
            if (mult[j] != 0)
            {
                mult[j]++;
            }
        }
    }
}
// Rook
else if (board[x, y] == "R" || board[x, y] == "r")
{
    int[] rookmov_x = { -1, 0, 1, 0 };
    int[] rookmov_y = { 0, -1, 0, 1 };
    int[] mult = { 1, 1, 1, 1 };
    int stop;
    while (true)
    {
        rookmov_x = new int[] { -1 * mult[0], 0 * mult[1], 1 * mult[2], 0 * mult[3] };
        rookmov_y = new int[] { 0 * mult[0], -1 * mult[1], 0 * mult[2], 1 * mult[3] };
        stop = 0;
        for (int j = 0; j < rookmov_x.Length; j++)
        {
            if (x + rookmov_x[j] < 1 || x + rookmov_x[j] > 8 || y + rookmov_y[j] < 1 || y + rookmov_y[j] > 8)
            {
                stop++;
                continue; // Skip moves that go out of bounds
            }
            if ((board[x + rookmov_x[j], y + rookmov_y[j]] == "-" || ((char.IsLower(board[x + rookmov_x[j], y + rookmov_y[j]][0]) && board[x, y] == "R") || (char.IsUpper(board[x + rookmov_x[j], y + rookmov_y[j]][0]) && board[x, y] == "r"))))
            {
                if (mult[j] != 0)
                {
                    i++;
                    legalmov_x[i] = x + rookmov_x[j];
                    legalmov_y[i] = y + rookmov_y[j];
                }

            }
            if (board[x + rookmov_x[j], y + rookmov_y[j]] != "-")
            {
                stop++;
                mult[j] = 0; // Stop moving in this direction if a piece is encountered
            }
        }
        if (stop >= 4)
        {
            break;
        }
        // multi++
        for (int j = 0; j < rookmov_x.Length; j++)
        {
            if (mult[j] != 0)
            {
                mult[j]++;
            }
        }
    }
}
// Queen
else if (board[x, y] == "Q" || board[x, y] == "q")
{
    int[] queenmov_x = { -1, 0, 1, 0, -1, -1, 1, 1 };
    int[] queenmov_y = { 0, -1, 0, 1, -1, 1, -1, 1 };
    int[] mult = { 1, 1, 1, 1, 1, 1, 1, 1 };
    int stop;
    while (true)
    {
        queenmov_x = new int[] { -1 * mult[0], 0 * mult[1], 1 * mult[2], 0 * mult[3], -1 * mult[4], -1 * mult[5], 1 * mult[6], 1 * mult[7] };
        queenmov_y = new int[] { 0 * mult[0], -1 * mult[1], 0 * mult[2], 1 * mult[3], -1 * mult[4], 1 * mult[5], -1 * mult[6], 1 * mult[7] };
        stop = 0;
        for (int j = 0; j < queenmov_x.Length; j++)
        {
            if (x + queenmov_x[j] < 1 || x + queenmov_x[j] > 8 || y + queenmov_y[j] < 1 || y + queenmov_y[j] > 8)
            {
                stop++;
                continue; // Skip moves that go out of bounds
            }
            if ((board[x + queenmov_x[j], y + queenmov_y[j]] == "-" || ((char.IsLower(board[x + queenmov_x[j], y + queenmov_y[j]][0]) && board[x, y] == "Q") || (char.IsUpper(board[x + queenmov_x[j], y + queenmov_y[j]][0]) && board[x, y] == "q"))))
            {
                if (mult[j] != 0)
                {
                    i++;
                    legalmov_x[i] = x + queenmov_x[j];
                    legalmov_y[i] = y + queenmov_y[j];
                }
            }
            if (board[x + queenmov_x[j], y + queenmov_y[j]] != "-")
            {
                stop++;
                mult[j] = 0; // Stop moving in this direction if a piece is encountered
            }
        }
        if (stop >= 8)
        {
            break;
        }
        // multi++ 
        for (int j = 0; j < queenmov_x.Length; j++)
        {
            if (mult[j] != 0)
            {
                mult[j]++;
            }
        }
    }
}
// King
else if (board[x, y] == "K" || board[x, y] == "k")
{
    int[] kingmov_x = { -1, 0, 1, 0, -1, -1, 1, 1 };
    int[] kingmov_y = { 0, -1, 0, 1, -1, 1, -1, 1 };
    for (int j = 0; j < kingmov_x.Length; j++)
    {
        if (x + kingmov_x[j] < 1 || x + kingmov_x[j] > 8 || y + kingmov_y[j] < 1 || y + kingmov_y[j] > 8)
        {
            continue; // Skip moves that go out of bounds
        }
        if (board[x + kingmov_x[j], y + kingmov_y[j]] == "-" || ((char.IsLower(board[x + kingmov_x[j], y + kingmov_y[j]][0]) && board[x, y] == "K") || (char.IsUpper(board[x + kingmov_x[j], y + kingmov_y[j]][0]) && board[x, y] == "k")))
        {
            i++;
            legalmov_x[i] = x + kingmov_x[j];
            legalmov_y[i] = y + kingmov_y[j];
        }
    }
}
        return new ArrayList<>();
    }

}
