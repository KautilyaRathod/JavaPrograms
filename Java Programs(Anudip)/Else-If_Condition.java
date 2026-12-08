import java.util.Scanner;

public class Conditional3 {
    
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int num;

        System.out.print("Enter a number: ");
        num = sc.nextInt();
//Check wheather the number is positive or negative or neutral
        if (num > 0)
        {
            System.out.println("Number is Positive " );
        }
        else if (num < 0)
        {
            System.out.println("Number is Negative" );
        }
        else
        {
            System.out.println("Number is Zero" );
        }
        sc.close();
    }
}
