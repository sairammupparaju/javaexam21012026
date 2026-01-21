/*Q11 (Analyze: Map vs List vs Set)
You need to store:
•	Product ID
•	Product Name
•	Quantity
Analyze which data structure is best and write a program accordingly.
Explain why the other two are not ideal
*/
import java.util.*;

class _16 {

    public static void main(String[] args) {

        Map<Integer, Product> productMap = new HashMap<>();

        productMap.put(101, new Product("Laptop", 5));
        productMap.put(102, new Product("Mouse", 20));
        productMap.put(103, new Product("Keyboard", 10));
        int searchId = 102;
        Product p = productMap.get(searchId);

        if (p != null) {
            System.out.println("Product Name: " + p.name);
            System.out.println("Quantity: " + p.quantity);
        }
    }
}
class Product {
    String name;
    int quantity;

    Product(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }
}

