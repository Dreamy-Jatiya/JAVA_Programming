// Throws: Demonstration of throws keyword and user-defined exception

import java.util.Scanner;

// User-defined checked exception
class DUException extends Exception {

    DUException(String msg) {
        super(msg); // Calls parent class constructor
    }
}

class BankExp {

    int acc_n;
    double bal;

    // Parameterized constructor
    BankExp(int acc_n) {
        this.acc_n = acc_n;
        this.bal = 1000; // Initial balance
    }

    // Method to display balance
    double dispBal() {
        return this.bal;
    }

    // Method to credit amount
    void creditBal(double amt) {
        bal = bal + amt;
    }

    // Method to debit amount
    // throws declares exceptions that may occur
    void debitBal(double amt) throws DUException, NullPointerException {

        if ((bal - amt) < 1000) {
            // Throw user-defined exception
            throw new DUException("can't debit");
        }
        else {
            bal = bal - amt;
        }
    }
}

public class ThrowsClauseB {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int ch;

        // Create object outside loop to maintain balance
        BankExp b1 = new BankExp(111);

        while (true) {

            // Display menu
            System.out.print("enter choice:");
            System.out.println("1:disp\n2:credit\n3:debit\n4:exit");

            ch = sc.nextInt();

            switch (ch) {

                // Display balance
                case 1:
                    System.out.println("bal:" + b1.dispBal());
                    break;

                // Credit amount
                case 2:
                    System.out.print("enter amt to credit:");
                    double cAmt = sc.nextDouble();

                    b1.creditBal(cAmt);

                    System.out.println("after credit:" + b1.dispBal());
                    break;

                // Debit amount
                case 3:
                    System.out.println("Enter amt to debit:");
                    double dAmt = sc.nextDouble();

                    try {
                        b1.debitBal(dAmt);
                    }
                    catch (Exception e) {
                        // Handle the exception
                        System.out.println("inside catch:" + e.toString());
                    }

                    System.out.println("after debit:" + b1.dispBal());
                    break;

                // Exit program
                case 4:
                    sc.close();
                    System.exit(0);
                    break;

                // Invalid choice
                default:
                    System.out.println("invalid choice");
                    break;
            }
        }
    }
}