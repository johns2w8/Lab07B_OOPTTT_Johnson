public class Board
{
    private char[][] grid;

    public Board()
    {
        grid = new char[3][3];
        resetBoard();
    }

    public void resetBoard()
    {
        for(int r = 0; r < 3; r++)
        {
            for(int c = 0; c < 3; c++)
            {
                grid[r][c] = ' ';
            }
        }
    }

    public boolean isSpaceEmpty(int row, int col)
    {
        return grid[row][col] == ' ';
    }

    public void placeMark(int row, int col, char mark)
    {
        grid[row][col] = mark;
    }

    public char getMark(int row, int col)
    {
        return grid[row][col];
    }

    public char[][] getGrid()
    {
        return grid;
    }
}
