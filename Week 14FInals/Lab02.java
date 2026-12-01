import java.util.Scanner;

public class Lab02 {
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

    public static void main(String[] args) {
        System.out.println("=== Store Stock Reorder Report ===");
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};
        int[] stock = new int[names.length];

        for (int i = 0; i < names.length; i++)
            stock[i] = readInt("Stock of " + names[i] + " (0-10000): ", 0, 10000);

        int totalStock = 0, totalOrder = 0;
        System.out.println();
        System.out.printf("%-10s %6s %8s %7s %8s %s%n", "Product", "Stock", "Reorder", "Target", "Order", "Status");
        for (int i = 0; i < names.length; i++) {
            totalStock += stock[i];
            boolean flagged = stock[i] <= reorder[i];     // at or below reorder level
            int suggested = flagged ? target[i] - stock[i] : 0;
            totalOrder += suggested;
            System.out.printf("%-10s %6d %8d %7d %8d %s%n", names[i], stock[i], reorder[i], target[i],
                    suggested, flagged ? "REORDER" : "OK");
        }
        System.out.println("\nTotal units in stock     : " + totalStock);
        System.out.println("Total suggested order    : " + totalOrder);
    }
}
