import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TicTacToe extends JFrame implements ActionListener {

    // All 8 ways to win: 3 rows, 3 columns, 2 diagonals (board positions 0-8)
    private static final int[][] WIN_LINES = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
        {0, 4, 8}, {2, 4, 6}
    };

    private final JButton[] cells = new JButton[9];
    private final JLabel status = new JLabel("", JLabel.CENTER);
    private final JButton newGame = new JButton("New Game");
    private boolean xTurn = true;
    private boolean gameOver = false;
    private int moves = 0;

    public TicTacToe() {
        super("Tic Tac Toe");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));
        getContentPane().setBackground(Color.CYAN);

        status.setFont(new Font("SansSerif", Font.BOLD, 20));
        status.setPreferredSize(new Dimension(300, 45));
        add(status, BorderLayout.NORTH);

        JPanel board = new JPanel(new GridLayout(3, 3, 4, 4));
        board.setOpaque(false);
        for (int i = 0; i < 9; i++) {
            cells[i] = new JButton("");
            cells[i].setFont(new Font("SansSerif", Font.BOLD, 48));
            cells[i].setOpaque(true);
            cells[i].addActionListener(this);
            board.add(cells[i]);
        }
        add(board, BorderLayout.CENTER);

        newGame.setFont(new Font("SansSerif", Font.BOLD, 16));
        newGame.addActionListener(e -> resetGame());
        add(newGame, BorderLayout.SOUTH);

        resetGame();
        setSize(360, 460);
        setLocationRelativeTo(null);   // centre of the screen
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();

        // ignore clicks after the game ended or on a filled square
        if (gameOver || !clicked.getText().isEmpty()) {
            return;
        }

        clicked.setText(xTurn ? "X" : "O");
        clicked.setForeground(xTurn ? Color.BLUE : Color.RED);
        moves++;

        String[] board = new String[9];
        for (int i = 0; i < 9; i++) {
            board[i] = cells[i].getText();
        }

        int[] line = findWinningLine(board);
        if (line != null) {
            for (int index : line) {
                cells[index].setBackground(Color.GREEN);   // highlight the winning line
            }
            String winner = xTurn ? "Player 1 (X)" : "Player 2 (O)";
            endGame(winner + " wins!");
        } else if (moves == 9) {
            endGame("It's a draw!");
        } else {
            xTurn = !xTurn;
            showTurn();
        }
    }

    // Returns the winning line (3 positions) or null if nobody has won yet.
    // Uses equals() to compare Strings, never ==
    static int[] findWinningLine(String[] board) {
        for (int[] line : WIN_LINES) {
            String a = board[line[0]];
            if (!a.isEmpty() && a.equals(board[line[1]]) && a.equals(board[line[2]])) {
                return line;
            }
        }
        return null;
    }

    private void endGame(String message) {
        gameOver = true;
        status.setText(message);
        JOptionPane.showMessageDialog(this, message);
    }

    private void showTurn() {
        status.setText(xTurn ? "Player 1 (X) turn" : "Player 2 (O) turn");
    }

    private void resetGame() {
        for (JButton cell : cells) {
            cell.setText("");
            cell.setBackground(null);
        }
        xTurn = true;
        gameOver = false;
        moves = 0;
        showTurn();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToe().setVisible(true));
    }
}
