package practice_two;

import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args){

        // Mad Libs Game

//        Scanner scanner = new Scanner(System.in);
//
//        String adjective1;
//        String noun1;
//        String adjective2;
//        String verb1;
//        String adjective3;
//
//        System.out.print("Enter an adjective (description): ");
//        adjective1 = scanner.nextLine();
//        System.out.print("Enter a noun (animal or person): ");
//        noun1 = scanner.nextLine();
//        System.out.print("Enter an adjective (description): ");
//        adjective2 = scanner.nextLine();
//        System.out.print("Enter a verb end with -ing (action): ");
//        verb1 = scanner.nextLine();
//        System.out.print("Enter an adjective (description): ");
//        adjective3 = scanner.nextLine();
//
//        System.out.println("\nToday, I went to a " + adjective1 + " zoo.");
//        System.out.println("In an exhibit, I saw a " + noun1 + ".");
//        System.out.println(noun1 + " was " + adjective2 + " and " + verb1 + "!");
//        System.out.println("I was " + adjective3 + "!");
//
//        scanner.close();

        // Arithmetic Operators

//        int x = 10;
//        int y = 2;
//        int z;

        // z = x + y;
        // z = x - y;
        // z = x * y;
        // z = x / y;
        // z = x % y; // returns the remainder


//        System.out.println(z);


        // Augmented Assignment Operators

//        int x = 10;
//        int y = 3;
        // x = x + y;
        // x  += y;
        // x -= y;
        // x *= y;
        // x /= y; // This doesn't give a decimal output because it's stored as int. To get the answer in decimal, the variables are to be stored as double as opposed to int.
        // x %= y;

//        System.out.println(x);

        // Increment and decrement operators

//        int x = 1;
//
//        x = x + 1;
//        //or
//        x += 1;
//        // or
//        x++;
//
//        x = x - 1;
//        //or
//        x -= 1;
//        //or
//        x--;

        // Order of operations (PEMDAS)

//        double result = 3 + 4 * (7 - 5) / 2.0;
//        System.out.println(result);


        // Shopping cart program

//        Scanner scanner = new Scanner(System.in);
//
//        String item;
//        double price;
//        int quantity;
//        char currency = '$';
//        double total;
//
//        System.out.println("What item would you like to buy?: ");
//        item = scanner.nextLine();
//
//        System.out.println("What is the price for each?: ");
//        price = scanner.nextDouble();
//
//        System.out.println("How many would you like?: ");
//        quantity = scanner.nextInt();
//
//        total = price * quantity;
//
//        System.out.println("\nYou have bought " + quantity + " " + item + "/s");
//        System.out.println("Your total is " + currency + total);
//
//        scanner.close();

        // if statement = performs a block of code if its condition is true

//        Scanner scanner = new Scanner(System.in);
//
//        String name;
//        int age;
//        boolean isStudent;
//
//        System.out.println("Enter your name: ");
//        name = scanner.nextLine();
//
//        System.out.println("Enter your age: ");
//        age = scanner.nextInt();
//
//        System.out.println("Are you a student (true/false): ");
//        isStudent = scanner.nextBoolean();


        // Group 1

//        if(name.isEmpty()){
//            System.out.println("You didn't enter your name!");
//        } else {
//            System.out.println("Hello " + name + "!");
//        }

        // Group 2

        // if statement is executed in order. if a top one is fulfilled, it doesn't get to subsequent ones.

//        if(age >= 65) {
//            System.out.println("You are a senior!");
//        } else if(age >= 18){
//            System.out.println("You are an adult!");
//        } else if(age < 0){
//            System.out.println("You haven't been born yet!");
//        } else if(age == 0){
//            System.out.println("You are a baby!");
//        } else{
//            System.out.println("You are a child!");
//        }

        // Group 3

//        if(isStudent){
//            System.out.println("You are a student!");
//        } else {
//            System.out.println("You are NOT a student!");
//        }

        // Random

//        Random random = new Random();
//
//        int number1;
//        int number2;
//        int number3;

        // random.nextInt(); generate random integer from just about negative 2 billion and positive 2 billion.

//        number1 = random.nextInt(1, 7); // 1 is inclusive, 7 is exclusive (can only give int 1,2,3,4,5, or 6)
//        number2 = random.nextInt(1, 7);
//        number3 = random.nextInt(1, 7);

//        System.out.println(number1);
//        System.out.println(number2);
//        System.out.println(number3);
//
//        double number;
//
//        number = random.nextDouble(); // generates a random number between 0 and one.
//
//        System.out.println(number);

//        boolean isHeads;
//
//        isHeads = random.nextBoolean();

//        System.out.println(isHeads);

//        if (isHeads){
//            System.out.println("HEADS");
//        } else {
//            System.out.println("TAILS");
//        }


        // Math class

//        System.out.println(Math.PI);
//        System.out.println(Math.E); // Eulers number
//
//        double result;

//        result = Math.pow(2, 3);
//        result = Math.abs(-5);
//        result = Math.sqrt(9);
//        result = Math.round(3.14);
//        result = Math.ceil(3.14);
//        result = Math.floor(3.99);
//        result = Math.max(10, 20);
//        result = Math.min(10, 20);
//
//        System.out.println(result);

        // Hypotenuse c = Math.sqrt(a^2 + b^2)

//        Scanner scanner = new Scanner(System.in);
//
//        double a;
//        double b;
//        double c;
//
//        System.out.println("Enter the length of side A: ");
//        a = scanner.nextDouble();
//
//        System.out.println("Enter the length of side B: ");
//        b = scanner.nextDouble();
//
//        c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
//
//        System.out.println("The hypotenuse (side c) is: " + c + "cm.");


        // Another Exercise
        // circumference = 2 * Math.PI * radius;
        // area = Math.PI * Math.pow(radius, 2);
        // volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3)

//        Scanner scanner = new Scanner(System.in);
//
//        double radius;
//        double circumference;
//        double area;
//        double volume;
//
//        System.out.println("Enter the radius: ");
//        radius = scanner.nextDouble();
//
//        circumference = 2 * Math.PI * radius;
//        area = Math.PI * Math.pow(radius, 2);
//        volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
//
//        System.out.println("The circumference is: " + circumference + "cm.");
//        System.out.printf("The circumference is: %fcm\n", circumference);
//        System.out.printf("The circumference is: %.1fcm\n", circumference);
//        System.out.println("The area is: " + area + "cm^2.");
//        System.out.println("The volume is: " + volume + "cm^3.");
//
//        scanner.close();

        // printf() = is a method used to format output

        // %[flags][width][.precision][specifier-character]
        // flags and specifier character

//        String name = "Jeremiah";
//        char firstLetter = 'J';
//        int age = 30;
//        double height = 60.5;
//        boolean isEmployed = true;
//
//        System.out.printf("Hello %s\n", name);
//        System.out.printf("Your name starts with a %c\n", firstLetter);
//        System.out.printf("You are %d years old\n", age); // d for integers
//        System.out.printf("You are %f inches tall\n", height); // f for floating point numbers (double)
//        System.out.printf("Employed: %b\n", isEmployed);
//
//        System.out.printf("%s is %d years old.", name, age);


        // %[flags][width][.precision][specifier-character]
        // Let's look at precision (.1, .2) -> %.1f

        // [flags]
        // + = output a plus
        // , = comma grouping separator
        // ( = negative numbers are enclosed in ()
        // space = display a minus if negative, space if positive


//        double price1 = 9000.99;
//        double price2 = 20340900.34;
//        double price3 = -56.19;
//
//        System.out.printf("%.1f\n", price1);
//        System.out.printf("%.1f\n", price2);
//        System.out.printf("%.2f\n", price3);
//
//        // + ==> to display a plus for positive numbers
//        System.out.printf("%+.1f\n", price1);
//        System.out.printf("%+.1f\n", price2);
//        System.out.printf("%+.2f\n", price3);
//
//        // , ==> to display comma for long numbers at thousandth place
//        System.out.printf("%,.1f\n", price1);
//        System.out.printf("%,.1f\n", price2);
//        System.out.printf("%,.2f\n", price3);
//
//        // ( ==> wraps any negative number in parentheses
//        System.out.printf("%,.1f\n", price1);
//        System.out.printf("%,(.1f\n", price2);
//        System.out.printf("%(.2f\n", price3);
//
//        // space ==> shows a minus if negative but space if positive - good for aligning numbers
//        System.out.printf("% .1f\n", price1);
//        System.out.printf("% .1f\n", price2);
//        System.out.printf("% .2f\n", price3);


        // %[flags][width][.precision][specifier-character]
        // Let's look at width

        // [width]
        // 0 = zero padding
        // number = right justified padding
        // negative number = left justified padding

//        int id1 = 1;
//        int id2 = 23;
//        int id3 = 456;
//        int id4 = 7890;

        // 0 = zero padding
//        System.out.printf("%04d\n", id1);
//        System.out.printf("%04d\n", id2);
//        System.out.printf("%04d\n", id3);
//        System.out.printf("%04d\n", id4);

        // number = right justified padding
//        System.out.printf("%4d\n", id1);
//        System.out.printf("%4d\n", id2);
//        System.out.printf("%4d\n", id3);
//        System.out.printf("%4d\n", id4);

        // negative number = left justified padding
//        System.out.printf("%-4d\n", id1);
//        System.out.printf("%-4d\n", id2);
//        System.out.printf("%-4d\n", id3);
//        System.out.printf("%-4d\n", id4);


        // Compound Interest Calculator

//        Scanner scanner = new Scanner(System.in);
//
//        double principal;
//        double rate;
//        int timesCompounded;
//        int years;
//        double amount;
//
//        System.out.println("Enter the principal amount: ");
//        principal = scanner.nextDouble();
//
//        System.out.println("Enter the interest rate (in %): ");
//        rate = scanner.nextDouble() / 100;
//
//        System.out.println("Enter the number of times compounded per year: ");
//        timesCompounded = scanner.nextInt();
//
//
//        System.out.println("Enter the number of years: ");
//        years = scanner.nextInt();
//
//        amount = principal * Math.pow(1 + rate / timesCompounded, timesCompounded * years);
//
//        System.out.println("The amount after " + years + " years is: $" + amount);
//        System.out.printf("The amount after %d years is $%,.1f", years, amount);
//
//
//
//        scanner.close();



        // Nested if statements

//        boolean isStudent = true;
//        boolean isSenior = false;
//        double price = 9.99;
//
//        if(isStudent){
//            if(isSenior){
//                System.out.println("You get a senior discount of 20%");
//                System.out.println("You get a student discount of 10%");
//                price *= 0.7;
//            } else {
//                System.out.println("You get a student discount of 10%");
//                price *= 0.9;
//            }
//        } else {
//            if(isSenior) {
//                System.out.println("You get a senior discount of 20%");
//                price *= 0.8;
//            } else {
//                price *= 1;
//            }
//        }
//
//        System.out.printf("The price of a ticket is: $%.2f", price);



        // String methods

//        String name = "Jeremiah Bankole";
//
//        int nameLength = name.length();
//        System.out.println(nameLength);

//        char letter = name.charAt(1); //Returns the character at the given index of a string.
//        int index = name.indexOf("o");
//        int lastIndex = name.lastIndexOf("o");
//
//        name = name.toUpperCase();
//        name = name.toLowerCase();
//        name = name.trim(); // to remove white spaces
//        name = name.replace("e", "o");
//        boolean nameIsEmpty = name.isEmpty();
//
//        if(nameIsEmpty){
//            System.out.println("Your name is empty!");
//        } else {
//            System.out.println("Hello, " + name);
//        }

//        String password = "Password";
//
//        if(name.contains(" ")){
//            System.out.println("Your name contains a space");
//        } else {
//            System.out.println("Your name doesn't contain any spaces.");
//        }
//        if(password.equalsIgnoreCase("password")){ // doesn't account for case sensitivity
//            System.out.println("Your name can't be password");
//        } else {
//            System.out.println("Hello " + name);
//        }

        // substring() = A method used to extract a portion of a string
        //                  .substring(start, end)

//        String email = "test@gmail.com";
//        String username = email.substring(0, 4);
//        String domain = email.substring(5, 14); // could also be ....substring(5)
//
//
//        System.out.println(username);
//        System.out.println(domain);


        // The above is not scalable for emails of different length and domain

        // Here is an optimal approach

//        Scanner scanner = new Scanner(System.in);
//
//        String email;
//        String username;
//        String domain;


//        System.out.println("Enter your email: ");

//        email = scanner.nextLine();
//
//        if(email.contains("@")){
//            username = email.substring(0, email.indexOf("@"));
//            domain = email.substring(email.indexOf("@") + 1);
//
//            System.out.println(username);
//            System.out.println(domain);
//        } else {
//            System.out.println("Email must contain @");
//        }
//
//        scanner.close();

    }

}
