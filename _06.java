/*Q1 (Collections – Choice of Collection)
Write a Java program to store student roll numbers such that:
•	Duplicate roll numbers are not allowed
•	Insertion order must be preserved
  Choose the best collection and justify your choice in comments.
*/
import java.util.*;
class Stroll{
    public static void main(String args[]){
        int[] ar={01,02,03,07,04,05,06,07,03};
                //Set<Integer> st = new LinkedHashSet<>();
        Set<Integer> st=new LinkedHashSet<>();
        for(int n:ar){
            st.add(n);
        }
        System.out.print(st.toString());
    }
}