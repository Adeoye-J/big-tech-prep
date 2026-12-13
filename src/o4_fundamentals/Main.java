package o4_fundamentals;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){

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

        Scanner scanner = new Scanner(System.in);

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

        int age = 0;

        System.out.println("Enter your age: ");
        age = scanner.nextInt();

        do {
            System.out.println("Your age can't be negative");
            System.out.println("Enter your age: ");
            age = scanner.nextInt();
        } while (age < 0);

        System.out.println("You are " + age + " years old.");




        scanner.close();

    }

}
