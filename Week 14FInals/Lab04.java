import java.util.Scanner;

public class Lab04 {
    static Scanner sc = new Scanner(System.in);

    // Reprompts until a whole number from min to max is entered
    static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v >= min && v <= max) return v;
                System.out.println("Invalid: enter a value from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid: enter a whole number.");
            }
        }
    }

    static int[][] seats = new int[4][5];

    static int available() {
        int count = 0;
        for (int r = 0; r < 4; r++)
            for (int c = 0; c < 5; c++)
                if (seats[r][c] == 0) count++;
        return count;
    }

    static void display() {
        System.out.println("      Col1 Col2 Col3 Col4 Col5   ([ ] available, [X] booked)");
        for (int r = 0; r < 4; r++) {
            System.out.print("Row " + (r + 1) + "  ");
            for (int c = 0; c < 5; c++) System.out.print(seats[r][c] == 0 ? "[ ]  " : "[X]  ");
            System.out.println();
        }
        System.out.println("Available seats: " + available());
    }

    public static void main(String[] args) {
        System.out.println("=== Classroom Seat Booking ===");
        display();
        boolean running = true;
        while (running) {
            System.out.println("\n1 Book  2 Cancel  3 Display  4 Exit");
            int choice = readInt("Choice: ", 1, 4);
            if (choice == 1 || choice == 2) {
                int row = readInt("Row (1-4): ", 1, 4) - 1;        // convert to zero-based index
                int col = readInt("Column (1-5): ", 1, 5) - 1;
                if (choice == 1) {
                    if (seats[row][col] == 1) System.out.println("Rejected: that seat is already booked.");
                    else { seats[row][col] = 1; System.out.println("Seat booked."); }
                } else {
                    if (seats[row][col] == 0) System.out.println("Rejected: that seat is not booked.");
                    else { seats[row][col] = 0; System.out.println("Booking cancelled."); }
                }
                System.out.println("Available seats: " + available());
            } else if (choice == 3) {
                display();
            } else {
                running = false;
            }
        }
        System.out.println("Goodbye!");
    }
}
