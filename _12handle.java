import java.util.Scanner;

class _12handle {
    static void validatePass(String password) throws _12cust {
        if (password.length()<8) {
            throw new _12cust("password length must greater than 8");
        }
        System.out.println("Valid password " + password);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            String pass = sc.nextLine();
            validatePass(pass); 
        }
        catch (_12cust e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        sc.close();
    }
}