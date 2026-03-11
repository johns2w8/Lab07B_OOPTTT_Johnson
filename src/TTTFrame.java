import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TTTFrame extends JFrame
{
    private TTTTile[][] gameBoard;
    private JButton quitButton;
    private TTTGame game;
    private JPanel gamePanel, titlePanel, quitPanel;
    private boolean gameOver = false;

    public TTTFrame()
    {
        gameBoard = new TTTTile[3][3];
        game = new TTTGame();

        setTitle("Tic Tac Toe");
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createTitlePanel();
        add(titlePanel, BorderLayout.NORTH);

        createGamePanel();
        add(gamePanel, BorderLayout.CENTER);

        createQuitPanel();
        add(quitPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

     private void createTitlePanel()
     {
         titlePanel = new JPanel();
         JLabel titleLabel = new JLabel("Tic Tac Toe");
         titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 24));
         titlePanel.add(titleLabel);
     }

     private void  createGamePanel()
     {
         gamePanel = new JPanel();
         gamePanel.setLayout(new GridLayout(3,3));
         for( int row = 0; row < 3; row++)
             for(int col= 0; col < 3; col++)
             {
                 int r = row;
                 int c = col;
                 gameBoard[r][c] = new TTTTile(r, c);
                 gameBoard[r][c].setText(" ");
                 gameBoard[r][c].addActionListener(e -> resolveMove(r, c));
                 gameBoard[r][c].setFont(new Font("Times New Roman", Font.BOLD, 60));
                 gamePanel.add(gameBoard[r][c]);
             }
     }

        private void createQuitPanel()
        {
            quitPanel = new JPanel();
            quitButton = new JButton("Quit");
            quitButton.addActionListener((ActionEvent ae) -> {
                int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to quit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
                if (response == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            });
            quitPanel.add(quitButton);
        }

        private void resolveMove(int row, int col)
        {
            if(gameOver)
                return;
            if(game.makeMove(row, col))
            {
                gameBoard[row][col].setText(String.valueOf(game.getCurrentPlayer() == 'X' ? 'O' : 'X'));
                char winner = game.checkWinner();
                if(winner != ' ')
                {
                    gameOver = true;
                    JOptionPane.showMessageDialog(this,  winner + " wins!", "Game Over", JOptionPane.INFORMATION_MESSAGE);

                    askReset();
                }
                else if(game.isDraw())
                {
                    gameOver = true;
                    JOptionPane.showMessageDialog(this, "It's a draw!", "Game Over", JOptionPane.INFORMATION_MESSAGE);

                    askReset();
                }
            }
        }

    private void resetBoard()
    {
        for(int r = 0; r < 3; r++)
        {
            for(int c = 0; c < 3; c++)
            {
                gameBoard[r][c].setText(" ");
            }
        }

        game.resetGame();
        gameOver = false;
    }

    private void askReset()
    {
        int response = JOptionPane.showConfirmDialog(this, "Play again?", "Game Over", JOptionPane.YES_NO_OPTION);

        if(response == JOptionPane.YES_OPTION)
        {
            resetBoard();
        }
        else
        {
            JOptionPane.showMessageDialog(this,  "Thanks for playing!", "Goodbye", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
    }

    public static void main(String[] args)
    {
        new TTTFrame();
    }

}
