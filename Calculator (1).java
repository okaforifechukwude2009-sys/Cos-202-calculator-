import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        System.out.println("========== SIMPLE CALCULATOR ==========");
        
        while (running) {
            try {
                System.out.print("\nEnter operation (+, -, *, /) or 'exit': ");
                String operation = scanner.nextLine().trim();
                
                if (operation.equalsIgnoreCase("exit")) {
                    System.out.println("Thank you for using the calculator!");
                    running = false;
                    break;
                }
                
                if (!operation.matches("[+\\-*/]")) {
                    System.out.println("Invalid operation! Please try again.");
                    continue;
                }
                
                System.out.print("Enter first number: ");
                double num1 = Double.parseDouble(scanner.nextLine());
                
                System.out.print("Enter second number: ");
                double num2 = Double.parseDouble(scanner.nextLine());
                
                double result;
                if (operation.equals("+")) result = num1 + num2;
                else if (operation.equals("-")) result = num1 - num2;
                else if (operation.equals("*")) result = num1 * num2;
                else if (operation.equals("/")) {
                    if (num2 == 0) {
                        System.out.println("Error: Cannot divide by zero!");
                        continue;
                    }
                    result = num1 / num2;
                } else continue;
                
                System.out.printf("Result: %.2f %s %.2f = %.2f%n", num1, operation, num2, result);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter valid numbers.");
            }
        }
        scanner.close();
    }
}