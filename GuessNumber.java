import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        int randomNum = (int)(Math.random() * 100) + 1; // Random number 1–100
        Scanner sc = new Scanner(System.in);

        System.out.print("Guess the number (1 to 100): ");
        int guess = sc.nextInt();

        if (guess == randomNum) {
            System.out.println("Correct! The number was " + randomNum);
        } else {
            System.out.println(" Wrong! The number was " + randomNum);
        }

        sc.close();
    }
}
