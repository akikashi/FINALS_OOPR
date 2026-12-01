import java.util.Scanner;

public class Lab03 {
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
        System.out.println("=== Branch Sales Matrix ===");
        int[][] sales = new int[3][5];
        for (int b = 0; b < 3; b++)
            for (int d = 0; d < 5; d++)
                sales[b][d] = readInt("Branch " + (b + 1) + ", Day " + (d + 1) + " sales (0-1000000): ", 0, 1000000);

        int[] branchTotal = new int[3];
        int[] dayTotal = new int[5];
        int grand = 0;
        for (int b = 0; b < 3; b++)
            for (int d = 0; d < 5; d++) {
                branchTotal[b] += sales[b][d];
                dayTotal[d] += sales[b][d];
                grand += sales[b][d];
            }

        System.out.println("\n--- Sales Matrix (PHP) ---");
        System.out.printf("%-10s", "");
        for (int d = 0; d < 5; d++) System.out.printf("%10s", "Day " + (d + 1));
        System.out.printf("%12s%n", "Total");
        for (int b = 0; b < 3; b++) {
            System.out.printf("%-10s", "Branch " + (b + 1));
            for (int d = 0; d < 5; d++) System.out.printf("%10d", sales[b][d]);
            System.out.printf("%12d%n", branchTotal[b]);
        }
        System.out.printf("%-10s", "Day total");
        for (int d = 0; d < 5; d++) System.out.printf("%10d", dayTotal[d]);
        System.out.printf("%12d%n", grand);

        int highest = branchTotal[0];
        for (int b = 1; b < 3; b++) if (branchTotal[b] > highest) highest = branchTotal[b];
        System.out.println("\nGrand total: PHP " + grand);
        System.out.println("Highest branch total: PHP " + highest);
        System.out.print("Branch(es) with the highest total: ");
        boolean first = true;
        for (int b = 0; b < 3; b++)
            if (branchTotal[b] == highest) { System.out.print((first ? "" : ", ") + "Branch " + (b + 1)); first = false; }
        System.out.println();
    }
}
