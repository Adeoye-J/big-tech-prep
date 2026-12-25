package o9_quiz_game_project;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        // Array of questions

        String[] questions = {"Which part of a computer is considered the brain?",
                              "Who is known as the father of computer?",
                              "What is the main function of a router?",
                              "What year was facebook launched?",
                              "What was the first programming language?"};

        // Options in a 2D

        String[][] options = {{"1. CPU", "2. Hard Drive", "3. RAM", "4. GPU"},
                              {"1. Steve Jobs", "2. Bill Gates", "3. Alan Turing", "4. Charles Babbage"},
                              {"1. Storing files", "2. Encrypting data", "3. Directing internet traffic", "4. Managing passwords"},
                              {"1. 2000", "2. 2004", "3. 2006", "4. 2008"},
                              {"1. COBOL", "2. C", "3. Fortran", "4. Assembly"}};

        int[] answers = {1, 4, 3, 2, 3};

        // Declare variables

        int score = 0;
        int guess;

        Scanner scanner = new Scanner(System.in);

        // Welcome message

        System.out.println("******************************");
        System.out.println("Welcome to the Java Quiz Game!");
        System.out.println("******************************");

        // Question listed through loop

        for (int i = 0; i < questions.length; i++){
            System.out.println(questions[i]);

            // Options listed
            for (String option: options[i]){
                System.out.println(option);
            }

            // Get guess from users
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            // Check guess to see if correct
            if (guess == answers[i]){
                score += 1;
                System.out.println("********");
                System.out.println("CORRECT!");
                System.out.println("********");
            } else {
                System.out.println("******");
                System.out.println("WRONG!");
                System.out.println("******");
            }
        }

        System.out.println("Your final score is: " + score + " out of " + questions.length);




        // End - display final score

        scanner.close();

    }

}
