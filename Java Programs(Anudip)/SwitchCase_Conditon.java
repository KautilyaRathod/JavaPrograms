import java.util.Scanner;

class Condittional4
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
//Declartion of variables
        int m1, m2, m3, m4, m5;
        int total;
        double percentage;
        int grade;

        System.out.print("Enter marks of 5 subjects: ");
        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();
        m4 = sc.nextInt();
        m5 = sc.nextInt();
//Calculate total and percentage
        total = m1 + m2 + m3 + m4 + m5;
        percentage = total / 5.0;
//Calculate Grade
        grade = (int) percentage / 10;

        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage);

        switch (grade)
        {
            case 10:
            case 9:
                System.out.println("Grade A");
                break;

            case 8:
                System.out.println("Grade B");
                break;

            case 7:
                System.out.println("Grade C");
                break;

            case 6:
                System.out.println("Grade D");
                break;

            case 5:
                System.out.println("Grade E");
                break;

            default:
                System.out.println("Fail");
        }

        sc.close();
    }
}