// String Exception

public class ExceptionDemo2B {
    public static void main(String[] args) {
        String str = null;

        try {
            // Calling a method on null causes NullPointerException
            System.out.println(str.toLowerCase());

        }
        catch (StringIndexOutOfBoundsException se) {
            // Handles invalid String index
            System.out.println("String EXP:" + se.toString());
        }
        catch (NullPointerException ne) {
            // Handles null reference exception
            System.out.println("Null pointer:" + ne.toString());
        }
        catch (Exception e) {
            // Handles any other exception
            System.out.println("Gen Exp!" + e.toString());
        }
    }
}