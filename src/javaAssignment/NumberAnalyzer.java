package javaAssignment;

import java.util.Scanner;


public class NumberAnalyzer {

    /**
     * Method 1
     */
    public static void printNumbersDescending() {
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
    }

    /**
     * Iterates through numbers 1 to 10 and prints whether each number is Even or Odd.
     * It uses the modulus operator (%) to determine if a number is divisible by 2.
     */
    public static void printEvenOrOdd() {
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " -> Even");
            } else {
                System.out.println(i + " -> Odd");
            }
        }
    }

    /**
     * Determines whether a given integer is positive, negative, or zero.
     * @return A String saying "Positive" if the number is greater than zero,
     *         "Negative" if it is less than zero, or "Zero" if it equals zero.
     */
    public static String checkNumberType(int number) {
        if (number > 0) {
            return "Positive";
        } else if (number < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }

    /**
     * Adds two integer numbers together and returns the result.
     * @param number1 The first integer to be added.
     * @param number2 The second integer to be added.
     * @return The sum of number1 and number2 as an integer.
     */
    public static int calculateSum(int number1, int number2) {
        return number1 + number2;
    }

    /**
     * The entry point of the Number Analyzer application.
     * Displays a menu using a do-while loop and handles user input
     * to call the appropriate method based on the chosen option.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            // Display the menu
            System.out.println("=========================");
            System.out.println("   Number Analyzer Menu  ");
            System.out.println("=========================");
            System.out.println("1 - Print Numbers 10 to 1");
            System.out.println("2 - Print Even/Odd Report");
            System.out.println("3 - Check Number Type");
            System.out.println("4 - Calculate Sum Between Two Numbers");
            System.out.println("5 - Exit");
            System.out.println("=========================");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    printNumbersDescending();
                    break;

                case 2:
                    printEvenOrOdd();
                    break;

                case 3:
                    System.out.print("Enter a number: ");
                    int num = scanner.nextInt();
                    String result = checkNumberType(num);
                    System.out.println("Result: " + result);
                    break;

                case 4:
                    System.out.print("Enter the first number: ");
                    int number1 = scanner.nextInt();
                    System.out.print("Enter the second number: ");
                    int number2 = scanner.nextInt();
                    int sum = calculateSum(number1, number2);
                    System.out.println("Sum = " + sum);
                    break;

                case 5:
                    System.out.println("Thank you for using Number Analyzer.");
                    break;

                default:
                    System.out.println("Invalid Choice");
                    break;
            }

        } while (choice != 5);

        scanner.close();
    }
}