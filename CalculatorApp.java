// NAME - SUBHRAJEET DASH
//ROLL NO - 2401350018
// COURSE - BTECH CSE (FULL STACK)
// SUBJCET - JAVA PROGRAMMING
//.....................................................................................................................
// File: CalculatorApp.java   (subhrajeet , 2401350018)

import java.util.Scanner;

// Calculator class demonstrating Method Overloading    (subhrajeet , 2401350018)
class Calculator {

    // Overloaded add methods    (subhrajeet , 2401350018)
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Subtract method     (subhrajeet , 2401350018)
    public int subtract(int a, int b) {
        return a - b;
    }

    // Multiply method     (subhrajeet , 2401350018)
    public double multiply(double a, double b) {
        return a * b;
    }

    // Divide method (simple check for divide by zero)   (subhrajeet , 2401350018)
    public double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero!");
            return 0;
        } else {
            return (double) a / b;
        }
    }
}

// Main class for user interface    (subhrajeet , 2401350018)
public class CalculatorApp {

    Scanner sc = new Scanner(System.in);
    Calculator calc = new Calculator();

    // Addition operation     (subhrajeet , 2401350018)
    public void performAddition() {
        System.out.println("\nChoose Addition Type:");
        System.out.println("1. Two integers");
        System.out.println("2. Two doubles");
        System.out.println("3. Three integers");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter first integer: ");
            int a = sc.nextInt();
            System.out.print("Enter second integer: ");
            int b = sc.nextInt();
            int result = calc.add(a, b);
            System.out.println("Result: " + result);
        } else if (choice == 2) {
            System.out.print("Enter first double: ");
            double a = sc.nextDouble();
            System.out.print("Enter second double: ");
            double b = sc.nextDouble();
            double result = calc.add(a, b);
            System.out.println("Result: " + result);
        } else if (choice == 3) {
            System.out.print("Enter three integers (a b c): ");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int result = calc.add(a, b, c);
            System.out.println("Result: " + result);
        } else {
            System.out.println("Invalid choice!");
        }
    }

    // Subtraction operation      (subhrajeet , 2401350018)
    public void performSubtraction() {
        System.out.print("\nEnter first integer: ");
        int a = sc.nextInt();
        System.out.print("Enter second integer: ");
        int b = sc.nextInt();
        int result = calc.subtract(a, b);
        System.out.println("Result: " + result);
    }

    // Multiplication operation     (subhrajeet , 2401350018)
    public void performMultiplication() {
        System.out.print("\nEnter first double: ");
        double a = sc.nextDouble();
        System.out.print("Enter second double: ");
        double b = sc.nextDouble();
        double result = calc.multiply(a, b);
        System.out.println("Result: " + result);
    }

    // Division operation     (subhrajeet , 2401350018)
    public void performDivision() {
        System.out.print("\nEnter numerator (integer): ");
        int a = sc.nextInt();
        System.out.print("Enter denominator (integer): ");
        int b = sc.nextInt();
        double result = calc.divide(a, b);
        System.out.println("Result: " + result);
    }

    // Menu     (subhrajeet , 2401350018)
    public void mainMenu() {
        int choice;
        do {
            System.out.println("\n===== Calculator Application =====");
            System.out.println("1. Add Numbers");
            System.out.println("2. Subtract Numbers");
            System.out.println("3. Multiply Numbers");
            System.out.println("4. Divide Numbers");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                performAddition();
            } else if (choice == 2) {
                performSubtraction();
            } else if (choice == 3) {
                performMultiplication();
            } else if (choice == 4) {
                performDivision();
            } else if (choice == 5) {
                System.out.println("Exiting... Thank you for using the Calculator!");
            } else {
                System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);
    }

    // Main method   (subhrajeet , 2401350018)
    public static void main(String[] args) {
        CalculatorApp app = new CalculatorApp();
        app.mainMenu();
    }
}
