import java.util.Scanner;

class Conditional5
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int age;
        char gender;

        System.out.print("Enter your age: ");
        age = sc.nextInt();

        System.out.print("Enter your gender (M/F): ");
        gender = sc.next().charAt(0);
//Check if the Age is less than 60 or above 
        if (age < 60)
        {
            System.out.println("ROI = 5%");
        }
        else if (age >= 60 && gender == 'M')
        {
            System.out.println("ROI = 5%");
        }
        else if (age >= 60 && gender == 'F')
        {
            System.out.println("ROI = 5.9%");
        }
        else
        {
            System.out.println("Invalid gender");
        }

        sc.close();
    }
}