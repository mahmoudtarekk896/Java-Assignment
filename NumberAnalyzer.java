package javaAssignment;
import java.util.Scanner;

public class NumberAnalyzer {

    /**
     * The entry point of the Number Analyzer program.
     * It displays a menu to the user and keeps running until the user chooses to exit.
     * Each menu option calls a specific method to perform a number-related task.
     *
     * @param args command-line arguments passed when the program starts (not used here)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int option;
        do {
            System.out.println("=========================\n" +
                    "Number Analyzer Menu\n" +
                    "=========================\n" +
                    "1 - Print Numbers 10 to 1\n" +
                    "2 - Print Even/Odd Report\n" +
                    "3 - Check Number Type\n" +
                    "4 - Calculate Sum Between Two Numbers\n" +
                    "5 - Exit\n" +
                    "=========================\n");
            option = input.nextInt();
            switch (option) {
                case 1:
                    printNumbersDescending();
                    break;
                case 2:
                    printEvenOrOdd();
                    break;
                case 3:
                    System.out.println("Enter Number to check type");
                    int number = input.nextInt();
                    checkNumberType(number);
                    break;
                case 4:
                    System.out.println("Enter two Numbers to Calculate");
                    int number1 = input.nextInt();
                    int number2 = input.nextInt();
                    System.out.println(calculateSum(number1, number2));
                    break;
                case 5:
                    System.out.println("Thank you for using Number Analyzer.");
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
            option++;
        } while (option <= 5);
    }

    /**
     * Prints integers starting from 10 and counts down to 1.
     * Each number is displayed on its own line in descending order.
     */
    public static void printNumbersDescending() {
        int num = 10;
        while (num >= 1) {
            System.out.println(num);
            num--;
        }
        return;
    }

    /**
     * Goes through numbers 1 to 10 and prints whether each one is even or odd.
     * A number is considered even if it is divisible by 2, otherwise it is odd.
     */
    public static void printEvenOrOdd() {
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i + "-> Even Number");
            } else {
                System.out.println(i + "-> Odd Number");
            }
        }
        return;
    }

    /**
     * Determines whether a given integer is positive, negative, or zero,
     * and prints the result to the console accordingly.
     *
     * @param number the integer value that will be evaluated for its type
     * @return an empty string as a placeholder since output is printed directly
     */
    public static String checkNumberType(int number) {
        if (number > 0) {
            System.out.println("•\tPositive");
        } else if (number < 0) {
            System.out.println("•\tNegative");
        } else {
            System.out.println("•\tZero");
        }
        return "";
    }

    /**
     * Adds two integers together and gives back their total.
     *
     * @param number1 the first integer to be included in the addition
     * @param number2 the second integer to be included in the addition
     * @return the result of adding number1 and number2 together
     */
    public static int calculateSum(int number1, int number2) {
        return number1 + number2;
    }
}