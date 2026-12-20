package o4_loops;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        // while loop = repeat some code forever
                    // while some condition remains true

//        Scanner scanner = new Scanner(System.in);
//
//        String name = "";
//
//        while(name.isEmpty()){
//            System.out.println("Enter your name: ");
//            name = scanner.nextLine();
//        }
//
//        System.out.println("Hello " + name);
//
//        scanner.close();

//        Scanner scanner = new Scanner(System.in);

//        int number = 0;
//
//        while (number < 1 || number > 10){
//            System.out.println("Enter a number between 1 and 10: ");
//            number = scanner.nextInt();
//        }
//
//        System.out.println("You picked " + number);



//        int age = 0;
//
//        System.out.println("Enter your age: ");
//        age = scanner.nextInt();
//
//        while (age < 0){
//            System.out.println("Your age can't be negative");
//            System.out.println("Enter your age: ");
//            age = scanner.nextInt();
//        }
//
//        System.out.println("You are " + age + " years old.");



        // To avoid repetition of code requesting for user inputs.

//        int age = 0;
//
//        System.out.println("Enter your age: ");
//        age = scanner.nextInt();
//
//        do {
//            System.out.println("Your age can't be negative");
//            System.out.println("Enter your age: ");
//            age = scanner.nextInt();
//        } while (age < 0);
//
//        System.out.println("You are " + age + " years old.");
//
//        scanner.close();


        // Number Guessing Game

//        Random random = new Random();
//        Scanner scanner = new Scanner(System.in);
//
//        int guess;
//        int attempts = 0;
//        int min = 1;
//        int max = 100;
//        int randomNumber = random.nextInt(min, max + 1); // First number is inclusive, second isn't.
//
//        System.out.println("Number Guessing Game");
//        System.out.printf("Guess a number between %d - %d: \n", min, max);
//
//        do {
//            System.out.println("Enter a guess: ");
//            guess = scanner.nextInt();
//            attempts++;
//
//            if(guess < randomNumber){
//                System.out.println("Too Low. Try Again!");
//            } else if (guess > randomNumber) {
//                System.out.println("Too High. Try Again!");
//            } else {
//                System.out.println("Correct. You guessed right. The number was " + randomNumber);
//                System.out.println("# of attempts: " + attempts);
//            }
//
//        } while (guess != randomNumber);
//
//        System.out.println("You have won!");
//
//        scanner.close();
//
//        System.out.println();





        // for loop = execute some code a certain amount of times

//        for(int i = 0; i < 10; i++){
//            System.out.println(i);
//            System.out.println("pizza");
//        }
//
//        for(int i = 1; i <= 10; i+=2){
//            System.out.println(i);
//            System.out.println("pizza");
//        }
//
//        for(int i = 10; i > 0; i--){
//            System.out.println(i);
//            System.out.println("pizza");
//        }

        // Example

//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Enter how many times you want to loop: ");
//        int max = scanner.nextInt();
//
//        for(int i = 1; i <= max; i++) {
//            System.out.println(i);
//        }
//
//        scanner.close();


        // counting down to a new year (kinda)

//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("How many seconds to count down from: ");
//        int start = scanner.nextInt();

//        int start = 10;

//        for (int i = start; i > 0; i--){
//            System.out.println(i);

            // Thread.sleep(1000); // Stalls for a second before executing the next.
            // When using the above make sure this is set
            // public static void main(String[] args) throws InterruptedException {}
//        }

//        System.out.println("Happy new year!");



        // break = break out of a loop (STOP)
        // continue = skip current iteration of a loop (SKIP)

//        for(int i = 0; i < 10; i++){
//
//            if (i == 5) {
//                break; // completely stops the loop
//            }
//
//            System.out.print(i + " ");
//        }
//
//        System.out.println("\n");
//
//        for(int i = 0; i < 10; i++){
//
//            if (i == 5) {
//                continue; // skips 5 and continues
//            }
//
//            System.out.print(i + " ");
//        }


        // Nested Loop = A loop inside another loop
        //                 Used often for matrices and DSA's

//        for (int i = 0; i <= 9; i++) {
//            System.out.print(i + " ");
//        }
//
//        System.out.println();
//
//        for (int i = 0; i <= 9; i++) {
//            System.out.print(i + " ");
//        }
//
//        System.out.println();

//        for (int i = 0; i <= 9; i++) {
//            System.out.print(i + " ");
//        }

//        The above forms more like a matrix but involves repetition

//        for (int i = 1; i <= 3; i++) {
//            System.out.println();
//            for (int j = 0; j <= 9; j++) {
//                System.out.print(j + " ");
//            }
//        }



        // Matrix of a symbol, user declares the number of rows and columns

        Scanner scanner = new Scanner(System.in);

        System.out.println("Number of rows: ");
        int rows = scanner.nextInt();

        System.out.println("Number of columns: ");
        int columns = scanner.nextInt();

        System.out.println("Symbol to iterate: ");
        char symbol = scanner.next().charAt(0);

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= columns; j++) {
                System.out.print(symbol);
            }
            System.out.println();
        }

        scanner.close();
    }

}
