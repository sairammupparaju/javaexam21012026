/*Q2 (Exception Handling – throw vs throws)
Create a method validateMarks(int marks) that:
•	Throws an exception if marks are less than 0 or greater than 100
•	The exception must be handled in main()
  Decide whether to use throw or throws at each place and implement accordingly.
*/
import java.util.Scanner;

class Except {
    static void validateMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100");
        }
        System.out.println("Marks are valid: " + marks);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int marks = sc.nextInt();
            validateMarks(marks); 
        }
        catch (InvalidMarksException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        sc.close();
    }
}
