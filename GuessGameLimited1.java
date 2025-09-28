
import java.util.Scanner;
import java.util.Random;

public class GuessGameLimited1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        String playAgain;

        do {
            int num = rand.nextInt(100) + 1;  // Random number 1–100
            int attempts = 5;

            System.out.println("\nGuess the number (1–100). You have " + attempts + " attempts.");

            for (int i = 1; i <= attempts; i++) {
                System.out.print("Attempt " + i + ": ");
                int guess = sc.nextInt();

                if (guess == num) {
                    System.out.println(" Correct! You guessed the number.");
                    break;
                } else if (guess > num) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Too low!");
                }

                if (i == attempts) {
                    System.out.println(" Out of attempts! The number was: " + num);
                }
            }

            // Ask user if they want to play again
            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = sc.next().toLowerCase();

        } while (playAgain.equals("yes"));

        System.out.println("Thanks for playing! ");
        sc.close();
    }
}
