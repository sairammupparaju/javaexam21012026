/*Q3 (Set Implementations)
Write a program to store employee names and print them in sorted order.
  Choose the best Set implementation and explain why others are not suitable.
*/
import java.util.*;
class _08sortset{
    public static void main(String args[]){
        String[] names={"ramu","sham","rani","kiran"};
        Set<String> st=new TreeSet<>();
        for(String str: names){
            st.add(str);
        }
        System.out.print(st.toString());
    }
}