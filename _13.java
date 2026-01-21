/*Q8 (Functional Interface + Lambda)
Create a functional interface Calculator with a method calculate(int a, int b).
•	Implement it using a lambda expression
•	Perform addition and multiplication
  Do not use anonymous inner class.
  */
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

public class _13 {
    public static void main(String[] args) {
        Calculator add = (a, b) -> a + b;
        System.out.println("Addition: " + add.calculate(10, 5));
        Calculator multiply = (a, b) -> a * b;
        System.out.println("Multiplication: " + multiply.calculate(10, 5));
    }
}
