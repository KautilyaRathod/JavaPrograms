import java.util.Scanner;

class Condition2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int num;

        System.out.print("Enter a number: ");
        num = sc.nextInt();
//Check wheather the number is positive or negative 
        if (num >= 0)
        {
            System.out.println("Cube = " + (num * num * num));
        }
        else
        {
            System.out.println("Square = " + (num * num));
        }

        sc.close();
    }
}