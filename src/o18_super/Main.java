package o18_super;

public class Main {

    public static void main(String[] args){

        // super = Refers to the parent class (subclass <- superclass)
        //         Used in constructors and method overriding
        //         Calls the parent constructor to initialize attributes

        Person person = new Person("Jeremiah", "Bankole");

//        person.showName();


        Student student = new Student("Jeremiah", "Bankole", 3.87);

//        student.showName();
//        System.out.println(student.gpa);

//        student.showGPA();

        Employee employee = new Employee("Jeremiah", "Bankole", 2000);

        employee.showSalary();
    }

}
