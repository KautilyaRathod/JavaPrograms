import java.util.Scanner;

public class Hotel {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
        int choice , item; 
        int total =0;
        char again ;
do{
        System.out.println("------Welcome to Heavenly Delusion------");
         System.out.println("Check our menu ");
         System.out.println("1. Starter");
         System.out.println("2. Main Course");
         System.out.println("3. Dessert");
//enter user choice from menu 
         System.out.println("Enter your choice ");
         choice = sc.nextInt();
//use of switch case for different choices 
         switch(choice){
         case 1:
        System.out.println("-----Starter-----");
         System.out.println("Masala Papad-----Rs. 80");
         System.out.println("Paneer Crispy-----Rs. 250");
         System.out.println("Paneer chilly-----Rs. 350");
         System.out.println("Item selected ");
         item = sc.nextInt();
//use of switch case for item selected and calculate total
            switch(item){
                case 1:
                    total= total + 80;
                    break;
                case 2:
                    total= total + 250;
                    break;
                case 3:
                    total= total + 350;
                    break;    
                default:
                    System.out.println("Invalid Item ");
            }
            break;
        case 2:
         System.out.println("-----Main Course-----");
         System.out.println("Punjabi Thali-----Rs. 200");
         System.out.println("Gujrati Thali-----Rs. 400");
         System.out.println("Maharatrian Thali -----Rs. 380");
         System.out.println("Item selected ");
         item = sc.nextInt();
//use of switch case for item selected and calculate total
            switch(item){
                case 1:
                    total= total + 200;
                    break;
                case 2:
                    total= total + 400;
                    break;
                case 3:
                    total= total + 380;
                    break;    
                default:
                    System.out.println("Invalid Item ");
            }
            break;
        case 3:
         System.out.println("-----Desert-----");
         System.out.println("Ice Cream-----Rs. 200");
         System.out.println("Choco Lava Cake-----Rs. 400");
         System.out.println("Brownie -----Rs. 380");
         System.out.println("Item selected ");
         item = sc.nextInt();
//use of switch case for item selected and calculate total
            switch(item){
                case 1:
                    total= total + 200;
                    break;
                case 2:
                    total= total + 400;
                    break;
                case 3:
                    total= total + 380;
                    break;    
                default:
                    System.out.println("Invalid Item ");
            }
            break;
        default:
                    System.out.println("Invalid Menu Choice  ");
         }
//Running while condition using char for asking anything else 
                    System.out.println("Anything else ");
                    again=sc.next().charAt(0);
}while(again=='Y'|| again=='y');
System.out.println("-----Final Bill------");
System.out.println("Total" + total);
System.out.println("Thank You For Visiting ");
}
    
}
