/*Q5 (Map Choice)
Create a program to store:
•	Key → Student ID
•	Value → Student Name
The output must be in insertion order.
  Choose the correct Map implementation and implement it.
*/
import java.util.*;
class _10map {
    public static void main(String[] args) {
        Map<Integer, String> studentMap = new LinkedHashMap<>();
        studentMap.put(104, "Sai");
        studentMap.put(102, "Ram");
        studentMap.put(103, "Kumar");
        studentMap.put(101, "Anil");
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
