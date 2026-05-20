import java.util.Scanner;
public class CalculatorApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String continueChoice;
        do{
        System.out.print(" Enter the first number: ");
        int num1 = sc.nextInt();
        System.out.print(" Enter the second number: ");
        int num2 = sc.nextInt();
        System.out.print("Enter your choice");
        System.out.println("\n===== Calculator Menu =====");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Modulus");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("result = " + (num1 + num2));
                break;
            case 2:
                System.out.println("result = " + (num1 - num2));
                break;
            case 3:
                System.out.println("Result = " + (num1 * num2));
                break;

            case 4:
                if (num2 != 0) {
                    System.out.println("Result = " + (num1 / num2));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            case 5:
                System.out.println("Result = " + (num1 % num2));
                break;

            default:
                System.out.println("Invalid choice");
        }
        System.out.println("\nDo you want to continue?c(yes/no): ");
        continueChoice = sc.next();
        System.out.println();
    }while(continueChoice.equalsIgnoreCase("yes"));
        System.out.println("calculator closed");
        sc.close();
    }
}
