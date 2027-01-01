package o18_super;

public class Student extends Person {

    double gpa;

    Student(String first, String last, double gpa){
        super(first, last); // super just refers to the Parent (Person), since that is already required for the Person constructor and is extended on this class
        this.gpa = gpa;
    }

    void showGPA(){
        System.out.println(this.first + "'s gpa is: " + this.gpa);
    }

}
