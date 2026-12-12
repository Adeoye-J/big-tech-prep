package o3_fundamentals;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        // ternary operator ? = Return 1 of 2 values if a condition is true

        // variable = (condition) ? ifTrue : ifFalse;

//        int score = 70;

//        if(score >= 60){
//            System.out.println("PASS");
//        } else {
//            System.out.println("FAIL");
//        }

//        String passOrFail = (score >= 60) ? "PASS" : "FAIL";

//        int number = 4;
//
//        String evenOrOdd = (number % 2 == 0) ? "EVEN" : "ODD";


//        int hours = 13;
//
//        String timeOfDay = (hours < 12) ? "A.M." : "P.M.";


//        int income = 60000;
//
//        double taxRate = (income >= 40000) ? 0.25 : 0.15;


//        Scanner scanner = new Scanner(System.in);
//
//        double temp;
//        double newTemp;
//        String unit;
//
//        System.out.println("Enter the temperature: ");
//        temp = scanner.nextDouble();
//
//        System.out.println("Convert to Celsius or Fahrenheit? (C or F): ");
//        unit = scanner.next().toUpperCase();  // using next() because we just want a single character not nextLine() for group of em.
//
//        newTemp = (unit.equals("C")) ? (temp - 32) * 5 / 9 : (temp * 5 / 9) + 32;
//
//        System.out.println(temp);
//        System.out.println(unit);
//
//        System.out.printf("%.1f°%s", newTemp, unit);
//
//        scanner.close();



        // Enhanced switch = A replacement to many else if statements (Java 14 feature)
//
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Enter the day of the week: ");
//        String day = scanner.nextLine();

//        switch (day) {
//            case "Monday" -> System.out.println("It is a weekday");
//            case "Tuesday" -> System.out.println("It is a weekday");
//            case "Wednesday" -> System.out.println("It is a weekday");
//            case "Thursday" -> System.out.println("It is a weekday");
//            case "Friday" -> System.out.println("It is a weekday");
//            case "Saturday" -> System.out.println("It is the weekend");
//            case "Sunday" -> System.out.println("It is the weekend");
//            default -> System.out.println(day + " is not a day!");
//        }

        // Consolidated format

//        switch (day) {
//            case "Monday" , "Tuesday", "Wednesday", "Thursday", "Friday" -> System.out.println("It is a weekday");
//            case "Saturday", "Sunday" -> System.out.println("It is the weekend");
//            default -> System.out.println(day + " is not a day!");
//        }


        // Calculator

//        Scanner scanner = new Scanner(System.in);
//
//        double num1;
//        double num2;
//        char operator;
//        double result = 0;
//        boolean validOperation = true;
//
//        System.out.println("Enter the first number: ");
//        num1 = scanner.nextDouble();
//
//        System.out.println("Enter an operator (+, -, *, /, ^): ");
//        operator = scanner.next().charAt(0);
//
//        System.out.println("Enter the second number: ");
//        num2 = scanner.nextDouble();
//
//        switch (operator){ // single quote for each case since it's a char.
//            case '+' -> result = num1 + num2;
//            case '-' -> result = num1 - num2;
//            case '*' -> result = num1 * num2;
//            case '/' -> {
//                if (num2 == 0){
//                    System.out.println("Cannot divide by zero");
//                    validOperation = false;
//                } else {
//                    result = num1 / num2;
//                }
//            }
//            case '^' -> result = Math.pow(num1, num2);
//            default -> {
//                System.out.println("Invalid operator!");
//                validOperation = false;
//            }
//        }
//
//        if(validOperation){
//            System.out.println(result);
//        }
//
//        scanner.close();



        // Logical operators in Java

        // && = AND
        // || = OR
        // ! = NOT

//        double temp = 20;
//        boolean isSunny = true;

//        if (temp <= 30 && temp >= 0){
//            System.out.println("The weather is good");
//        }

//        if (temp <= 30 && temp >= 0 && isSunny){
//            System.out.println("The weather is good");
//            System.out.println("It is sunny outside");
//        } else if (temp <= 30 && temp >= 0 && !isSunny){
//            System.out.println("The weather is good");
//            System.out.println("It is cloudy outside");
//        } else if (temp > 30 || temp < 0){
//            System.out.println("The weather is bad");
//        }


        // Username check

        // Usernames must be between 4 - 12 characters
        // Usernames must not contain spaces or underscores

        Scanner scanner = new Scanner(System.in);

        String username;

        System.out.println("Enter your username: ");
        username = scanner.nextLine();

        if (username.length() < 4 || username.length() > 12) {
            System.out.println("Username must be between 4-12 characters.");
        } else if (username.contains(" ") || username.contains("_")){
            System.out.println("Usernames must not contain spaces or underscores.");
        } else {
            System.out.println("Welcome " + username);
        }

        scanner.close();

    }

}

















