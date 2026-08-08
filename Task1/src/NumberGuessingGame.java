import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalScore = 0;
        int roundsWon = 0;
        boolean keepPlaying = true;

        System.out.println("--- WELCOME TO THE NUMBER GUESSING GAME ---");

        while (keepPlaying) {
            System.out.print("\nEnter the secret number for this round (1-100): ");
            int targetNumber = sc.nextInt();

            while (targetNumber < 1 || targetNumber > 100) {
                System.out.print("Invalid choice! Enter a number between 1 and 100: ");
                targetNumber = sc.nextInt();
            }

            for (int i = 0; i < 30; i++) {
                System.out.println();
            }

            int maxAttempts = 7;
            boolean guessedRight = false;

            System.out.println("Secret number set! You have " + maxAttempts + " attempts to guess it.");

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == targetNumber) {
                    System.out.println("Great job! You guessed it in " + attempt + " attempt(s)!");
                    guessedRight = true;
                    roundsWon++;

                    int roundScore = (maxAttempts - attempt + 1) * 10;
                    totalScore += roundScore;
                    System.out.println("Points earned: " + roundScore);
                    break;
                } else if (guess > targetNumber) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Too low!");
                }

                int remaining = maxAttempts - attempt;
                if (remaining > 0) {
                    System.out.println("Attempts remaining: " + remaining);
                }
            }

            if (!guessedRight) {
                System.out.println("Game over for this round! The correct number was: " + targetNumber);
            }

            System.out.print("\nDo you want to play another round? (1 for Yes / 0 for No): ");
            int choice = sc.nextInt();
            if (choice != 1) {
                keepPlaying = false;
            }
        }

        System.out.println("\n-------------------------------------------");
        System.out.println("FINAL STATS:");
        System.out.println("Rounds Won : " + roundsWon);
        System.out.println("Total Score: " + totalScore);
        System.out.println("Thanks for playing!");

        sc.close();
    }
}
