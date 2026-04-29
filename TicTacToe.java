/*
 * TicTacToe - UC5
 * Validates whether a move is within bounds and the cell is empty.
 * Concepts: Conditional logic, boundary checking, defensive programming
 */

public class TicTacToe {

    // Pre-filled board for testing
    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    public static void main(String[] args) {

        // Test cases
        System.out.println(isValidMove(1, 1)); // true
        System.out.println(isValidMove(3, 0)); // false (out of bounds)

        board[1][1] = 'X';
        System.out.println(isValidMove(1, 1)); // false (already filled)
    }

    // Validation logic
    static boolean isValidMove(int row, int col) {

        // Check boundaries
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }
}