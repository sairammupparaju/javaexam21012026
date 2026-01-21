//remove duplicates in Array
import java.util.*;

class RemoveDuplicates {
    public static void main(String args[]) {
        int[] ar = {1,2,3,4,3,2,5};

        Set<Integer> set = new LinkedHashSet<>();
        for(int k : ar)
            set.add(k);

        System.out.println(set);
    }
}
