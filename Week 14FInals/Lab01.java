import java.util.Scanner;

public class Lab01 {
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
        System.out.println("=== Exam Score Statistics ===");
        int n = readInt("Number of students (1-50): ", 1, 50);
        int[] scores = new int[n];
        for (int i = 0; i < n; i++)
            scores[i] = readInt("Score of student " + (i + 1) + " (0-100): ", 0, 100);

        int sum = 0, highest = scores[0], lowest = scores[0], pass = 0, fail = 0;
        for (int i = 0; i < n; i++) {
            sum += scores[i];
            if (scores[i] > highest) highest = scores[i];
            if (scores[i] < lowest) lowest = scores[i];
            if (scores[i] >= 75) pass++; else fail++;
        }
        System.out.println("\n--- Summary ---");
        System.out.printf("Average : %.2f%n", (double) sum / n);
        System.out.println("Highest : " + highest);
        System.out.println("Lowest  : " + lowest);
        System.out.println("Passing (>= 75): " + pass);
        System.out.println("Failing (< 75) : " + fail);
        System.out.print("Student number(s) with the highest score: ");
        boolean first = true;
        for (int i = 0; i < n; i++) {
            if (scores[i] == highest) {
                System.out.print((first ? "" : ", ") + (i + 1));
                first = false;
            }
        }
        System.out.println();
    }
}
