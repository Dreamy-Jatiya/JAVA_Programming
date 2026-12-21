//WAP to demonstrate NumberFormatException using try-catch blocks
// by converting a String into an Integer using Integer.parseInt().

import java.util.InputMismatchException;
import java.util.Scanner;

public class NuberFormatExpB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String:");//123

        try {
            String s = sc.next();//Accept string input
            int a = Integer.parseInt(s);//Convert String into Integer

            System.out.println("Number: " + a);

        }
        catch(NumberFormatException nf) {
            //Handles invalid string-to-number conversion
            System.out.println("Number Format EXP!:" + nf.toString());
        }
        catch(InputMismatchException ie) {
            //Handles invalid input type
            System.out.println("In Catch:" + ie.toString());
        }
        catch(Exception e) {
            //Handles any other exception
            System.out.println("Gen catch!" + e.toString());
        }

        sc.close();//Close Scanner
    }
}