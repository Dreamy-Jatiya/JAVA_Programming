// Throw Clause: Explicitly throw an exception

import java.util.Scanner;

public class ThrowDemoB {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            // Scanner automatically closes after try block

            System.out.print("Enter age:");
            int age = sc.nextInt(); // Accept age from user

            if (age < 18) {
                // Throw exception if age is below 18
                throw new IllegalArgumentException("Invalid Age!");
            }
            else {
                // Display message if eligible to vote
                System.out.println("Your Voter ID is valid");
            }
        }
    }
}