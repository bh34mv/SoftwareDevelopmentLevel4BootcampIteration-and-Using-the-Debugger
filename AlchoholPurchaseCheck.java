import java.util.Scanner;

public class AlchoholPurchaseCheck {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Please enter your age: ");
        double age = scanner.nextDouble();
        
        if (age > 17) {
            System.out.println("You may purchase alcohol.");
        }
        else {
            System.out.println("You must wait until you are 18 to purchase alchohol.");
        }
    }
}