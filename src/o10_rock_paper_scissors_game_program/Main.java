package o10_rock_paper_scissors_game_program;

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        // ROCK PAPER SCISSORS GAME

        // Declare variables

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"rock", "paper", "scissors"};
        String playerChoice;
        String computerChoice;
        String playAgain = "yes";

        do {
            // Get a choice from the user
            System.out.print("Enter your move (rock, paper, scissors): ");
            playerChoice = scanner.nextLine().toLowerCase();

            // Check validity of player choice
            if (!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissors")){
                System.out.println("Invalid choice");
                continue;
            }

            // Get random choice for the computer
            computerChoice = choices[random.nextInt(3)]; // 0, 1, or 2
            System.out.println("Computer choice: " + computerChoice);

            // Check win conditions
            if (playerChoice.equals(computerChoice)){ // We cannot use == because it only compares the memory address and not the actual values
                System.out.println("It's a tie!");
            } else if ((playerChoice.equals("rock") && computerChoice.equals("scissors")) ||
                    (playerChoice.equals("paper") && computerChoice.equals("rock")) ||
                    (playerChoice.equals("scissors") && computerChoice.equals("paper")) ){
                System.out.println("You win!");
            } else {
                System.out.println("You lose!");
            }

            // Ask to play again?
            System.out.print("Play again (yes/no): ");
            playAgain = scanner.nextLine().toLowerCase();

        } while (playAgain.equals("yes"));


        // Goodbye message
        System.out.println("Thanks for playing!");

        scanner.close();

    }

}
