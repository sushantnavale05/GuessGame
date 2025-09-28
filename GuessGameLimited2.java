import java.util.Scanner;
import java.util.Random;

public class GuessGameLimited2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        String playAgain;
        int totalScore = 0;

        do {
            int num = rand.nextInt(100) + 1;  // Random number 1–100
            int attempts = 5;
            boolean guessedCorrectly = false;

            System.out.println("\nGuess the number (1–100). You have " + attempts + " attempts.");

            for (int i = 1; i <= attempts; i++) {
                System.out.print("Attempt " + i + ": ");
                int guess = sc.nextInt();

                if (guess == num) {
                    int roundScore = attempts - i + 1;  // More points for fewer attempts
                    totalScore += roundScore;
                    System.out.println(" Correct! You guessed the number.");
                    System.out.println("You scored " + roundScore + " points this round.");
                    guessedCorrectly = true;
                    break;
                } else if (guess > num) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Too low!");
                }
            }

            if (!guessedCorrectly) {
                System.out.println(" Out of attempts! The number was: " + num);
                System.out.println("You scored 0 points this round.");
            }

            System.out.println("Your total score: " + totalScore);

            // Ask user if they want to play again
            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = sc.next().toLowerCase();

        } while (playAgain.equals("yes"));

        System.out.println("Thanks for playing! Your final score: " + totalScore + " of the game");
        sc.close();
    }
}
