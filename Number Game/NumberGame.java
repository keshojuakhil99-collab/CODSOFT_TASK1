import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        char playAgain;

        System.out.println("======================================");
        System.out.println("     WELCOME TO THE NUMBER GAME");
        System.out.println("======================================");

        do {

            int secretNumber = random.nextInt(100) + 1;
            int attempts = 10;
            boolean guessedCorrectly = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have " + attempts + " attempts to guess it.");

            while (attempts > 0) {

                System.out.print("\nEnter your guess: ");
                int guess = sc.nextInt();

                if (guess == secretNumber) {
                    System.out.println("🎉 Congratulations! You guessed the correct number.");
                    guessedCorrectly = true;
                    score++;
                    break;
                } else if (guess < secretNumber) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("Too High!");
                }

                attempts--;
                System.out.println("Attempts Left: " + attempts);
            }

            if (!guessedCorrectly) {
                System.out.println("\nYou have used all your attempts.");
                System.out.println("The correct number was: " + secretNumber);
            }

            System.out.println("\nCurrent Score: " + score);

            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("\n======================================");
        System.out.println("Final Score: " + score);
        System.out.println("Thank you for playing!");
        System.out.println("======================================");

        sc.close();
    }
}