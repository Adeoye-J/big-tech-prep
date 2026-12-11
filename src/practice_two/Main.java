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

        Random random = new Random();

        int number1;
        int number2;
        int number3;

        // random.nextInt(); generate random integer from just about negative 2 billion and positive 2 billion.

        number1 = random.nextInt(1, 7); // 1 is inclusive, 7 is exclusive (can only give int 1,2,3,4,5, or 6)
        number2 = random.nextInt(1, 7);
        number3 = random.nextInt(1, 7);

        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);

        double number;

        number = random.nextDouble(); // generates a random number between 0 and one.

        System.out.println(number);

        boolean isHeads;

        isHeads = random.nextBoolean();

//        System.out.println(isHeads);

        if (isHeads){
            System.out.println("HEADS");
        } else {
            System.out.println("TAILS");
        }

    }

}
