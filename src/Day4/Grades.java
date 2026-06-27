package Day4;

import java.util.Scanner;

public class Grades {

    private static int[] grades;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("How many grades? ");
        grades = new int[scanner.nextInt()];

        getGrades();

        printGrades();

        System.out.println("Sum = " + calculateSum());
        System.out.println("Average = " + String.format("%.1f", calculateAvg()));
        System.out.println("Highest = " + getHighest());
        System.out.println("Lowest = " + getLowest());
    }

    public static void getGrades() {
        for (int i = 0; i < grades.length; i++) {
            System.out.print("Enter Grade " + (i + 1) + ": ");
            grades[i] = scanner.nextInt();
        }
    }

    public static void printGrades() {
        System.out.println("Grades:");
        for (int grade : grades) {
            System.out.println(grade);
        }
    }

    public static int calculateSum() {
        int sum = 0;

        for (int grade : grades) {
            sum += grade;
        }

        return sum;
    }

    public static double calculateAvg() {
        return (double) calculateSum() / grades.length;
    }

    public static int getHighest() {
        int highest = grades[0];

        for (int grade : grades) {
            if (grade > highest) {
                highest = grade;
            }
        }

        return highest;
    }

    public static int getLowest() {
        int lowest = grades[0];

        for (int grade : grades) {
            if (grade < lowest) {
                lowest = grade;
            }
        }

        return lowest;
    }
}