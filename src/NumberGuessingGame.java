
import java.util.Scanner;
public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numberToGuess = (int) (Math.random() * 100) + 1;
        int guess, attempts = 0;
        int maxAttempts = 10;
        boolean hasGuessed = false;
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("Try to guess the number between 1 and 100 (max " + maxAttempts + " attempts).");
        while (attempts < maxAttempts) {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
            attempts++;
            if (guess < numberToGuess) {
                System.out.println("Too low!");
            } else if (guess > numberToGuess) {
                System.out.println("Too high!");
            } else {
                System.out.println("Congratulations! You guessed it in " + attempts + " attempts.");
                hasGuessed = true;
                break;
            }
        }
        if (!hasGuessed) {
            System.out.println("Sorry! You've used all your attempts. The number was: " + numberToGuess);
        }
        scanner.close();
    }
}
