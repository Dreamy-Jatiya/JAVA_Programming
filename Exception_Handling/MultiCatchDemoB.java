// Try with Multiple Catch Blocks
// It demonstrates the use of multiple catch blocks with a finally block.

public class MultiCatchDemoB {
    public static void main(String[] args) {

        int a=20,b=30;
        int arr[]={5,6,89};

        try{
            int ans=a/b; // Perform division
            System.out.println("ans:"+(ans));

            System.out.println(arr[5]); // Access invalid array index

        }
        catch(ArithmeticException e){
            // Handle arithmetic exception (e.g. division by zero)
            System.out.println("In Catch:"+e.toString());
        }
        catch(ArrayIndexOutOfBoundsException ae){
            // Handle invalid array index exception
            System.out.println("Array Exp!"+ae.toString());
        }
        catch(Exception e){
            // Handle any other general exception
            System.out.println("Gen Exp:"+e.toString());
        }
        finally{
            // Finally block always executes
            System.out.println("finally always exe");
        }
    }
}