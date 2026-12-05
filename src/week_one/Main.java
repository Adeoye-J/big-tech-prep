package week_one;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        // System.out.print("I love pizza");
        // System.out.print("It's very lovely!");

        System.out.println("I love pizza");
        System.out.println("It's very lovely!");
        System.out.println("This is perfect!");

        // 2 Steps to creating a variable
        // -------------------------------
        // 1. declaration
        // 2. assignment

        int age = 21;
        System.out.println(age);

        // int age = 23.4;
        // The above returns an error - int not double (incompatible types)

        System.out.println("My age is " + age);

        double price = 19;
        double gpa = 3.48;
        double temperature = 23.44;

        System.out.println("$" + price); // $19.0

        char currency = '$'; // chars are enclosed in single quotes
        char symbol = '!';
        char grade = 'D';

        System.out.println(grade);

        boolean isStudent = true; //camelCase
        boolean forSale = true;
        boolean isOnline = true;

        System.out.println(isStudent);

        if(isStudent){
            System.out.println("You are a student!");
        } else {
            System.out.println("You are NOT a student!");
        }

        // There are other data types - long, float, byte, short, void


        // Reference

        String name = "Jeremiah"; //Strings are enclosed in double quotes.
        String food = "pizza";
        String email = "jerry@gmail.com";
        String color = "yellow";
        String car = "Mustang";

        System.out.println("Hello " + name);
        System.out.println("Your favorite food is " + food);
        System.out.println("Your best color is " + color);
        System.out.println("You love riding the " + car + " car.");

        System.out.println("Hello " + name + ". Your favorites are " + food + color + car );
        System.out.println("Hello " + name + ". Your favorites are " + food + ", " + color + ", and " + car );

        if(forSale){
            System.out.println("There is a " + car + " for sale.");
        } else {
            System.out.println("The " + car + " is not for sale.");
        }

        // Scanner allows us accept user input in java

        // imported above --- import java.util.Scanner;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String firstName = scanner.nextLine();
        System.out.println("Hello " + firstName);

        scanner.close();
    }

}
