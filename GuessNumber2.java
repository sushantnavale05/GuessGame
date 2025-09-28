import java.util.Random;
import java.util.Scanner;

public class GuessNumber2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Generate a random number between 1 and 100
        int numberToGuess = random.nextInt(100) + 1;
        int userGuess;

        System.out.println("Guess a number between 1 and 100:");

        // Loop until the correct guess
        while (true) {
            userGuess = scanner.nextInt();

            if (userGuess == numberToGuess) {
                System.out.println("🎉 Correct! You guessed the number.");
                break;
            } else if (userGuess > numberToGuess) {
                System.out.println("Too high! Try again:");
            } else {
                System.out.println("Too low! Try again:");
            }
        }

        scanner.close();
    }
}
