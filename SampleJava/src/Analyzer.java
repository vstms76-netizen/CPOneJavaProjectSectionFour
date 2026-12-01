import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Analyzer {
    // STATIC VARIABLE: belongs to the class.
    static int sum = 0;

    // STATIC METHOD: prints a message.
    static void show(String message) {
        System.out.println(message);
    }

    // OVERLOADING: same name, different parameters.
    static void show(String label, int value) {
        System.out.println(label + ": " + value);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        show("How many numbers? Enter 3 to 5:");
        int amount = scan.nextInt();

        // WHILE: keep asking while the amount is invalid.
        while (amount < 3 || amount > 5) {
            show("Try again. Enter 3 to 5:");
            amount = scan.nextInt();
        }

        // ARRAY: its size stays fixed after creation.
        int[] numbers = new int[amount];

        // LIST: grows as we add positive numbers.
        List<Integer> positives = new ArrayList<>();

        // FOR: use an index to store each input.
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scan.nextInt();
        }

        // Start comparisons with the first entered number.
        int largest = numbers[0];
        int smallest = numbers[0];
        int even = 0;
        int odd = 0;

        show("--- Numbers ---");

        // FOREACH: visit each value in the array.
        for (int number : numbers) {
            show("Number", number);
            sum += number; // Add this number to the sum.

            if (number > largest) {
                largest = number;
            }

            if (number < smallest) {
                smallest = number;
            }

            // % gives the remainder after division.
            if (number % 2 == 0) {
                even++; // Increase the even counter.
            } else {
                odd++;
            }

            // Separate check: a number can be even AND positive.
            if (number > 0) {
                positives.add(number);
            }
        }

        // Cast to double so division keeps decimal places.
        double average = (double) sum / numbers.length;

        show("--- Results ---");
        show("Sum", sum);
        show("Largest", largest);
        show("Smallest", smallest);
        show("Even count", even);
        show("Odd count", odd);
        show("Positive count", positives.size());

        System.out.println("Average: " + average);
        System.out.println("Positive numbers: " + positives);

        scan.close();
    }
}