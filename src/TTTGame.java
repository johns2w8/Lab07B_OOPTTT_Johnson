import javax.swing.*;

public class TTTGame
{
    private Board board;
    private char currentPlayer;

    public TTTGame()
    {
        board = new Board();
        currentPlayer = 'X';
    }

    public char getCurrentPlayer()
    {
        return currentPlayer;
    }

    public boolean makeMove(int row, int col)
    {
        if(board.isSpaceEmpty(row, col))
        {
            board.placeMark(row, col, currentPlayer);
            switchPlayer();
            return true;
        }

        JOptionPane.showMessageDialog(null, "That space is taken. Please choose another.", "Invalid Move", JOptionPane.WARNING_MESSAGE);
        return false;
    }

    private void switchPlayer()
    {
        if(currentPlayer == 'X')
        {
            currentPlayer = 'O';
        }
        else
            currentPlayer = 'X';
    }

    public Board getBoard()
    {
        return board;
    }

    public char checkWinner()
    {
        char[][] g = board.getGrid();

        // Check rows
        for(int r = 0; r < 3; r++)
        {
            if(g[r][0] != ' ' &&
                    g[r][0] == g[r][1] &&
                    g[r][1] == g[r][2])
            {
                return g[r][0];
            }
        }

        // Check columns
        for(int c = 0; c < 3; c++)
        {
            if(g[0][c] != ' ' &&
                    g[0][c] == g[1][c] &&
                    g[1][c] == g[2][c])
            {
                return g[0][c];
            }
        }

        // Check diagonal (top-left → bottom-right)
        if(g[0][0] != ' ' &&
                g[0][0] == g[1][1] &&
                g[1][1] == g[2][2])
        {
            return g[0][0];
        }

        // Check diagonal (top-right → bottom-left)
        if(g[0][2] != ' ' &&
                g[0][2] == g[1][1] &&
                g[1][1] == g[2][0])
        {
            return g[0][2];
        }

        return ' ';
    }

    public boolean isDraw()
    {
        if(checkWinner() != ' ')
            return false;

        char[][] g = board.getGrid();

        for(int r = 0; r < 3; r++)
        {
            for(int c = 0; c < 3; c++)
            {
                if(g[r][c] == ' ')
                    return false;
            }
        }

        return true;
    }

    public void resetGame()
    {
        board.resetBoard();
        currentPlayer = 'X';
    }
}
