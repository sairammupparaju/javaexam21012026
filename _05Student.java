/*Inheritance
Consider a Java program where a class Student extends a class Person and overrides a method showRole().
Write the program and display the role of the student object using the overridden method.*/
class Person{
    void showRole(){
        System.out.println("we are in person class");
    }
}
class Student extends Person{
    void showRole(){
        System.out.println("we are in student class");
    }
    public static void main(String args[]){
        Student obj=new Student();
        obj.showRole();
    }
}
