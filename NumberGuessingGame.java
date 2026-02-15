import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int number = random.nextInt(100) + 1;
        int guess = 0;
        int attempts = 5;

        System.out.println("===== Number Guessing Game =====");
        System.out.println("Guess a number between 1 and 100");
        System.out.println("You have 5 attempts\n");

        for(int i = 1; i <= attempts; i++) {

            System.out.print("Attempt " + i + " - Enter your guess: ");

            if(sc.hasNextInt()) {
                guess = sc.nextInt();
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); 
                i--; 
                continue;
            }

            if(guess == number) {
                System.out.println("🎉 Correct! You won the game.");
                break;
            }
            else if(guess > number) {
                System.out.println("Too high!");
            }
            else {
                System.out.println("Too low!");
            }

            if(i == attempts) {
                System.out.println("\nGame Over! The correct number was: " + number);
            }
        }

        sc.close();
    }
}
