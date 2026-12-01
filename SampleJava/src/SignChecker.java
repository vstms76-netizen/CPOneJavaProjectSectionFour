import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SignChecker {

    static void show(String message) {
        System.out.println(message);
    }

    static void show(int number) {
        System.out.println(number);
    }
    static  int calls = 0;

    static void sayHello() {
        System.out.println("Hello");
        calls++;
        
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        
    

        int number = scan.nextInt();

        if(number > 0) {
            System.out.println("Positive");
        }else if(number == 0) {
            System.out.println("Zero");
        }else if(number < 0) {
            System.out.println("Negative");
        }else {
            System.out.println("Invalid");
        }

        System.out.print("Enter 1 to 5: ");
            int number1 = scan.nextInt();

            while(number1 < 1 || number1 > 5) {
                System.out.print("Invalid. Enter 1 to 5 only.");
                number1 = scan.nextInt();
            }
            System.out.println("Accepted");

        int sum = 0;
        
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            int value = scan.nextInt();
            sum += value;
        }
        System.out.println("Sum: " + sum);

        int [] numbers2 = new int[3];

        for (int i = 0; i < numbers2.length; i++) {
            System.out.print("Enter a number: ");
            numbers2[i] = scan.nextInt();
        }

        for (int numbera : numbers2) {
            System.out.println(numbera);
        }

        List<Integer> values = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter a number: ");
            values.add(scan.nextInt());
        } 

        for (int item : values) {
            System.out.println(item);
        }

        System.out.println("Count: " + values.size());

        sayHello();
        sayHello();

        show("Review time!");
        show(25);

        System.out.println("Calls: " + calls);

    scan.close();
    }
} 

