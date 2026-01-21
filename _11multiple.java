/*Q6 (Nested try-catch)
Write a program where:
•	Inner try handles ArithmeticException
•	Outer try handles ArrayIndexOutOfBoundsException
Demonstrate exception propagation using nested try-catch blocks.
*/
import java.util.*;
class _11multiple{
    public static void main(String args[]){
        int[] ar={1,2,3,4,0};
        try{
            try{
                int k=ar[0]/ar[5];
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("ArrayIndexOutOfBoundsException error");
            }
        }
        catch(ArithmeticException e){
            System.out.println("ArithmeticException error");
        }
    }
}