import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your like: ");
        String like = sc.nextLine();

        System.out.print("Enter your dislike: ");
        String dislike = sc.nextLine();

        System.out.println("Name: " + name);
        System.out.println("Like: " + like);
        System.out.println("Dislike: " + dislike);

        sc.close();
    }
}