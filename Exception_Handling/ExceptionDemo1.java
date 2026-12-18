// Using try, catch and finally block

import java.util.Scanner;

public class ExceptionDemo1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a & b:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Welcome to DU");

        try {
            // Code that may generate an exception
            int ans = a / b;
            System.out.println("Ans: " + ans);

        } catch (Exception e) {
            // Handles the exception if division by zero occurs
            System.out.println("Can't divide number by zero! " + e);
        } finally {
            // Finally block always executes
            System.out.println("Finally block always executes!");

            // Closing the Scanner resource
            sc.close();
        }

        // Executes after the try-catch-finally block
        System.out.println("Thanks for the visit.");
    }
}