package o1_fundamentals;

public class Main {

    public static void main(String[] args){

        // System.out.print("I love pizza");
        // System.out.print("It's very lovely!");

//        System.out.println("I love pizza");
//        System.out.println("It's very lovely!");
//        System.out.println("This is perfect!");

        // 2 Steps to creating a variable
        // -------------------------------
        // 1. declaration
        // 2. assignment

//        int age = 21;
//        System.out.println(age);

        // int age = 23.4;
        // The above returns an error - int not double (incompatible types)

//        System.out.println("My age is " + age);
//
//        double price = 19;
//        double gpa = 3.48;
//        double temperature = 23.44;
//
//        System.out.println("$" + price); // $19.0

//        char currency = '$'; // chars are enclosed in single quotes
//        char symbol = '!';
//        char grade = 'D';
//
//        System.out.println(grade);
//
//        boolean isStudent = true; //camelCase
//        boolean forSale = true;
//        boolean isOnline = true;
//
//        System.out.println(isStudent);
//
//        if(isStudent){
//            System.out.println("You are a student!");
//        } else {
//            System.out.println("You are NOT a student!");
//        }

        // There are other data types - long, float, byte, short, void


        // Reference

//        String name = "Jeremiah"; //Strings are enclosed in double quotes.
//        String food = "pizza";
//        String email = "jerry@gmail.com";
//        String color = "yellow";
//        String car = "Mustang";
//
//        System.out.println("Hello " + name);
//        System.out.println("Your favorite food is " + food);
//        System.out.println("Your best color is " + color);
//        System.out.println("You love riding the " + car + " car.");
//
//        System.out.println("Hello " + name + ". Your favorites are " + food + color + car );
//        System.out.println("Hello " + name + ". Your favorites are " + food + ", " + color + ", and " + car );
//
//        if(forSale){
//            System.out.println("There is a " + car + " for sale.");
//        } else {
//            System.out.println("The " + car + " is not for sale.");
//        }

        // Scanner allows us accept user input in java

        // imported above --- import java.util.Scanner;

//        Scanner scanner = new Scanner(System.in);

        // System.out.print("Enter your name: ");
        // Could also be "print" to place the cursor directly in front of the prompt.

//        System.out.println("Enter your name: ");
//        String firstName = scanner.nextLine();
//
//        System.out.println("Enter your age: ");
//        int myAge = scanner.nextInt();
//
//        System.out.println("What is your GPA? ");
//        double gradePointAverage = scanner.nextDouble();
//
//        System.out.println("Are you a lecturer? (true/false): ");
//        boolean isLecturer = scanner.nextBoolean();
//
//        System.out.println("Hello " + firstName);
//        System.out.println("You are " + myAge + " years old");
//        System.out.println("Your GPA is " + gradePointAverage);
        // System.out.println("Lecturer: " + isLecturer);

//        if(isLecturer){
//            System.out.println("You are enrolled as a Lecturer");
//        } else {
//            System.out.println("You are enrolled as a student");
//        }



        // COMMON ISSUES

//        Scanner scanner = new Scanner(System.in);

//        When you accept an integer or double followed by a string of texts, tapping enter produces a nextline character "/n" and is picked up as the value for the strings' next line selection

//        System.out.print("Enter your age: ");
//        int age = scanner.nextInt();
//        scanner.nextLine(); // This solves the problem
//
//        System.out.print("Enter your favorite color: ");
//        String color = scanner.nextLine();
//
//        System.out.println("You are " + age + " years old.");
//        System.out.println("You like the color " + color);

        // Calculate the area of a rectangle

//        double width = 0;
//        double height = 0;
//        double area = 0;
//
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Enter the width: ");
//        width = scanner.nextDouble();
//
//        System.out.println("Enter the height: ");
//        height = scanner.nextDouble();
//
//        area = width * height;

//        System.out.println("The area is: " + area + "cm^2");

//        scanner.close();
    }

}
