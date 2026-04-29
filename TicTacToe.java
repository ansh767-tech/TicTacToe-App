import java.util.Scanner;
import java.util.Random;

/*
 * TicTacToe - UC8
 * Full game loop with human vs computer
 */

public class TicTacToe {

    static char[][] board = new char[3][3];

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    static char humanSymbol = 'X';
    static char computerSymbol = 'O';

    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {

        initializeBoard();

        while (!gameOver) {

            printBoard();

            if (isHumanTurn) {
                humanMove();
            } else {
                computerMove();
            }

            if (checkWin()) {
                printBoard();
                if (isHumanTurn) {
                    System.out.println("Human wins!");
                } else {
                    System.out.println("Computer wins!");
                }
                gameOver = true;
            } else if (isBoardFull()) {
                printBoard();
                System.out.println("It's a draw!");
                gameOver = true;
            } else {
                isHumanTurn = !isHumanTurn; // switch turn
            }
        }
    }

    // ================= BASIC METHODS =================

    static void initializeBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = '-';
    }

    static void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    // ================= HUMAN MOVE =================

    static void humanMove() {
        while (true) {
            System.out.print("Enter slot (1-9): ");
            int slot = sc.nextInt();

            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            if (isValidMove(row, col)) {
                placeMove(row, col, humanSymbol);
                break;
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }
    }

    // ================= COMPUTER MOVE =================

    static void computerMove() {
        while (true) {
            int slot = rand.nextInt(9) + 1;

            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            if (isValidMove(row, col)) {
                placeMove(row, col, computerSymbol);
                System.out.println("Computer chose: " + slot);
                break;
            }
        }
    }

    // ================= CORE LOGIC =================

    static boolean isValidMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) return false;
        return board[row][col] == '-';
    }

    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // ================= WIN & DRAW =================

    static boolean checkWin() {

        // Rows
        for (int i = 0; i < 3; i++)
            if (board[i][0] != '-' &&
                board[i][0] == board[i][1] &&
                board[i][1] == board[i][2])
                return true;

        // Columns
        for (int i = 0; i < 3; i++)
            if (board[0][i] != '-' &&
                board[0][i] == board[1][i] &&
                board[1][i] == board[2][i])
                return true;

        // Diagonals
        if (board[0][0] != '-' &&
            board[0][0] == board[1][1] &&
            board[1][1] == board[2][2])
            return true;

        if (board[0][2] != '-' &&
            board[0][2] == board[1][1] &&
            board[1][1] == board[2][0])
            return true;

        return false;
    }

    static boolean isBoardFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == '-')
                    return false;
        return true;
    }
}