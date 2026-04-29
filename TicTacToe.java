/*
 * TicTacToe
 * UC10 checks whether the game has ended in a draw
 * (no empty cells AND no winner).
 */

public class TicTacToe {

    static char[][] board = {
        {'X', 'O', 'X'},
        {'X', 'O', 'O'},
        {'O', 'X', 'X'}
    };

    public static void main(String[] args) {
        System.out.println(isDraw());
    }

    // Draw = board full AND no winner
    static boolean isDraw() {

        // If someone has already won → not a draw
        if (hasWon('X') || hasWon('O')) {
            return false;
        }

        // Check for any empty cell
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c] == '-') {
                    return false;
                }
            }
        }

        return true;
    }

    // Reuse UC9 logic
    static boolean hasWon(char symbol) {

        // Rows
        for (int i = 0; i < 3; i++)
            if (board[i][0] == symbol &&
                board[i][1] == symbol &&
                board[i][2] == symbol)
                return true;

        // Columns
        for (int i = 0; i < 3; i++)
            if (board[0][i] == symbol &&
                board[1][i] == symbol &&
                board[2][i] == symbol)
                return true;

        // Diagonals
        if (board[0][0] == symbol &&
            board[1][1] == symbol &&
            board[2][2] == symbol)
            return true;

        if (board[0][2] == symbol &&
            board[1][1] == symbol &&
            board[2][0] == symbol)
            return true;

        return false;
    }
}