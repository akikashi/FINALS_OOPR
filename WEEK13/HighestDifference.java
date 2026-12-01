import java.util.Scanner;

public class HighestDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.print("Enter five numbers: ");
        for (int i = 0; i < numbers.length; i++) {
            while (!sc.hasNextInt()) {          // skip anything that is not a whole number
                System.out.println("'" + sc.next() + "' is not a whole number. Try again.");
            }
            numbers[i] = sc.nextInt();
        }

        int highest = numbers[0];
        for (int n : numbers) {
            if (n > highest) highest = n;
        }

        System.out.println("The highest is: " + highest);
        System.out.println("The difference from the highest are:");
        for (int n : numbers) {
            System.out.println(highest + " - " + n + " = " + (highest - n));
        }
    }
}
