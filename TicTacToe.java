import java.util.Scanner;

/*
 * TicTacToe - UC3
 * Reads a slot number (1–9) entered by the user.
 * Focus: Input handling without validation.
 */

public class TicTacToe {

    // Entry point
    public static void main(String[] args) {

        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);

    }

    // Reads slot input from user
    static int getUserSlot() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter slot number (1-9): ");
        int slot = sc.nextInt();

        return slot;
    }
}