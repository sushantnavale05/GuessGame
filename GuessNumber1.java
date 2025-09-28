import java.util.Scanner;
import java.util.Random;

public class GuessNumber1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int num = rand.nextInt(100) + 1;  // Random number 1–100

        System.out.print("Enter your guess (1–100): ");
        int guess = sc.nextInt();

        if (guess == num) {
            System.out.println("Correct!");
        } else if (guess > num) {
            System.out.println("Too high!");
        } else {
            System.out.println("Too low!");
        }

        System.out.println("The number was: " + num);
        sc.close();
    }
}
