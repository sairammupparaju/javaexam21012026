
        /*
         * HashSet is chosen because:
         * 1. It stores only unique usernames
         * 2. It provides fast lookup (O(1) average time)
         * 3. Order is not required, so no overhead of maintaining order
         */
import java.util.*;

class _15 {

    public static void main(String[] args) {

        Set<String> usernames = new HashSet<>();

        usernames.add("sairam");
        usernames.add("kumar");
        usernames.add("anil");
        usernames.add("sairam"); 
        if (usernames.contains("kumar")) {
            System.out.println("Username exists");
        }

        System.out.println("All usernames: " + usernames);
    }
}
