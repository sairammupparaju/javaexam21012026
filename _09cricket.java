/*Q4 (List vs Set)
You are asked to store cricket scores ball-by-ball, where:
•	Duplicate values are allowed
•	Order matters
Write a program and choose the most appropriate collection.
*/
import java.util.*;
class _09cricket{
    public static void main(String args[]){
        System.out.println("enter no of balls");
        Scanner sc=new Scanner(System.in);
        int  n=sc.nextInt();
        List<Integer> lt=new ArrayList<>();
        for(int i=0;i<n;i++){
            System.out.println("enter the score of ball :"+i);
            lt.add(sc.nextInt());
        }
        System.out.println(lt.toString());
    }
}