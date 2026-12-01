import java.util.Scanner;

public class Lab05 {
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
        System.out.println("=== Temperature Monitoring ===");
        int[][] temp = new int[3][4];
        for (int s = 0; s < 3; s++)
            for (int p = 0; p < 4; p++)
                temp[s][p] = readInt("Sensor " + (s + 1) + ", Period " + (p + 1) + " (-20 to 60 C): ", -20, 60);

        System.out.println("\n--- Average per sensor ---");
        for (int s = 0; s < 3; s++) {
            int sum = 0;
            for (int p = 0; p < 4; p++) sum += temp[s][p];
            System.out.printf("Sensor %d: %.2f C%n", s + 1, sum / 4.0);
        }

        System.out.println("\n--- Alerts (reading > 35 C) ---");
        boolean alert = false;
        for (int s = 0; s < 3; s++)
            for (int p = 0; p < 4; p++)
                if (temp[s][p] > 35) {
                    System.out.println("Sensor " + (s + 1) + ", Period " + (p + 1) + ": " + temp[s][p] + " C");
                    alert = true;
                }
        if (!alert) System.out.println("No alerts.");

        int max = temp[0][0];
        for (int s = 0; s < 3; s++)
            for (int p = 0; p < 4; p++)
                if (temp[s][p] > max) max = temp[s][p];
        System.out.println("\nMaximum temperature: " + max + " C at:");
        for (int s = 0; s < 3; s++)
            for (int p = 0; p < 4; p++)
                if (temp[s][p] == max) System.out.println("  Sensor " + (s + 1) + ", Period " + (p + 1));
    }
}
