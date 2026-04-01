import java.util.Scanner;

public class SafeCalculator {

    public void run() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter first number (or exit)- ");
            String input1 = scanner.nextLine().trim();

            if (input1.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }

            System.out.print("Enter second number: ");
            String input2 = scanner.nextLine().trim();

            try {
                int num1 = Integer.parseInt(input1);
                int num2 = Integer.parseInt(input2);

                int result = num1 / num2;
                System.out.println("Result: " + num1 + " / " + num2 + " = " + result);

            } catch (ArithmeticException e) {
                System.out.println("Error: Cannot divide by zero.");
                System.out.println("Try again.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter valid integers only.");
            }
        }

        scanner.close();
    }
}