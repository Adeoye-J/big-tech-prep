package o13_constructors;

public class Student {

    String name;
    int age;
    double gpa;
    boolean isEnrolled;

    // Setting up a constructor
    Student(String name, int age, double gpa){
        // this refers to the object we're currently working in.
        // More like "student1.name = name;" and for another instance "student5.name = name"
        this.name = name;
        this.age = age;
        this.gpa = gpa;
        this.isEnrolled = true; // We don't necessarily need to pass in an argument to every attribute. In this case, a student object will always set isEnrolled to true.
    }

    void study(){
        System.out.println(this.name + " is studying.");
    }

}
