/*Q2
Control Flow
Initialize a character variable in a program and print 'Alphabet' if the initialized value is an alphabet,
 print 'Digit' if the initialized value is a number, and print 'Special Character', if the initialized value is anything else.
Q3*/
class ControlFlow{
    public static void main(String args[]){
        char ch='a';
        if(Character.isAlphabetic(ch)){
            System.out.println("Alphabet");
        }
        else if(Character.isDigit(ch)){
            System.out.println("Digit");
        }
        else{
            System.out.println("Special character");
        }
    }
}
