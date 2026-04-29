/*
 * TicTacToe - UC6
 * Places a player's symbol on the board at the given position.
 * Concepts: State update, array indexing, reusable methods
 */

public class TicTacToe {

    static char[][] board = new char[3][3];

    public static void main(String[] args) {

        // Initialize board first (important)
        initializeBoard();

        // Place a sample move
        placeMove(0, 0, 'X');

        // Verify update
        System.out.println("Cell (0,0): " + board[0][0]);
    }

    // Fill board with '-'
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    // Place symbol at given position
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}