
import java.util.Random;
import java.util.Scanner;

public class Guess {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {  // scanner auto-closes
            Random rand = new Random();

            int roundsPlayed = 0;
            int roundsWon = 0;
            boolean playAgain = true;

            System.out.println("Welcome to the Number Guessing Game!");

            while (playAgain) {
                int numberToGuess = rand.nextInt(100) + 1; // random number 1–100
                int attemptsLeft = 7; // ✅ 7 attempts allowed
                boolean guessedCorrectly = false;

                System.out.println();
                System.out.println("I am thinking of a number between 1 and 100.");
                System.out.println("You have " + attemptsLeft + " attempts to guess it!");

                // Guess loop
                while (attemptsLeft > 0) {
                    System.out.print("\nEnter your guess (" + attemptsLeft + " attempts left): ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Please enter a valid number!");
                        sc.nextLine(); // discard invalid input
                        continue;
                    }

                    int guess = sc.nextInt();
                    sc.nextLine(); // consume newline
                    attemptsLeft--;

                    if (guess == numberToGuess) {
                        System.out.println("Correct! You guessed the number.");
                        guessedCorrectly = true;
                        roundsWon++;
                        break;
                    } else if (guess < numberToGuess) {
                        System.out.println("Too low!");
                    } else {
                        System.out.println("Too high!");
                    }
                }

                if (!guessedCorrectly) {
                    System.out.println("You're out of attempts! The number was: " + numberToGuess);
                }

                roundsPlayed++;
                System.out.println("\nScore: " + roundsWon + "/" + roundsPlayed + " rounds won.");

                System.out.print("\nDo you want to play again? (y/n): ");
                String choice = sc.nextLine().trim().toLowerCase();
                playAgain = choice.equals("y");
            }

            System.out.println("\nThanks for playing!");
            System.out.println("Rounds Won: " + roundsWon);
            System.out.println("Rounds Played: " + roundsPlayed);
        }
    }
}
