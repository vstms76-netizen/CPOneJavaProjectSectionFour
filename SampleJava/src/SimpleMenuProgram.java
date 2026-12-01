import java.util.Scanner;

public class SimpleMenuProgram {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("[1]Hello");
        System.out.println("[2]Display Numbers from 1 to 5");
        System.out.println("[3]Display Even Numbers from 2 to 10");
        System.out.println("[4] End");

        int option = scan.nextInt();
        

        if (option < 1 || option > 5) {
            System.out.print("Invalid choose 1 - 4");
        }

        if(option == 1) {
            System.out.println("Hello!");
        }else if (option == 2) {
            System.out.print("1, 2, 3, 4, 5");
        }else if (option == 3){
            System.out.print("2, 4, 6 ,8 ,10");
        }else {
            System.out.print("Thankyou im die.");
        }

    }
}

/*public class Finals {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        List<Integer> grades = new ArrayList<>();

        for(int i = 0; i < 5; i++) {
             System.out.println("Enter Grade " + (i + 1) + ":");
              int number1 = scan.nextInt();
              grades.add(number1); 
        }

          int passed = 0;           
        
        for(int grade : grades) {
            if(grade >= 75){
                passed++;
            }

     
        }
        System.out.print("Passed students: " + passed);
        scan.close();
    }
}*/