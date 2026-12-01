import java.util.Scanner;

public class EvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[10];

        System.out.println("Enter ten numbers:");
        for (int i = 0; i < numbers.length; i++) {
            while (!sc.hasNextInt()) {          // skip anything that is not a whole number
                System.out.println("'" + sc.next() + "' is not a whole number. Try again.");
            }
            numbers[i] = sc.nextInt();
        }

        System.out.println("Here is the list of Even number/s:");
        boolean found = false;
        for (int n : numbers) {
            if (n % 2 == 0) {
                System.out.print(n + " ");
                found = true;
            }
        }
        if (!found) System.out.print("None");
        System.out.println();
    }
}
