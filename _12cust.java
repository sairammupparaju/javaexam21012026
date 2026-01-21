/*Q7 (User-Defined Exception)
Create a user-defined exception InvalidPasswordException and:
•	Throw it if password length < 8
•	Handle it in main()
*/
import java.util.*;
class _12cust extends Exception {
    public _12cust(String password) {
        super(password);
    }
}
