
import java.util.Scanner;

class Condition1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int number = sc.nextInt();
        
//Check if the number is even or not 
        if (number % 2 == 0) {

            int square = number * number;
            System.out.println("Square = " + square);

        }

        sc.close();
    }
}
