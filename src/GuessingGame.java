import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    private int numberToGuess;
    private int maxAttempts = 5;
    private ArrayList<Integer> guesses;
    private String playerName;

    // Constructor initializes the guesses list and generates a random number
    public GuessingGame() {
        this.guesses = new ArrayList<>();
        Random rand = new Random();
        this.numberToGuess = rand.nextInt(50) + 1; // Number between 1 and 50
    }

    // Method to set the player's name
    public void setPlayerName(String name) {
        this.playerName = name;
    }

    // Main method to play the game
    public void playGame() {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        printWelcomeMessage();

        while (playAgain) {
            guesses.clear(); // Clear previous guesses
            numberToGuess = new Random().nextInt(50) + 1; // Generate new number
            boolean guessed = false;
            int attempts = 0;
            Integer previousGuess = null;

            while (attempts < maxAttempts && !guessed) {
                System.out.print("Enter your guess: ");
                int guess = getGuess(scanner);

                if (guesses.contains(guess)) {
                    System.out.println("You already guessed this number! Try a different one.");
                    continue; // Do not count repeated guess
                }

                guesses.add(guess);
                attempts++;

                guessed = checkGuess(guess, previousGuess);
                previousGuess = guess;
            }

            printResult(guessed, attempts);

            // Save guesses to file
            FileManager.saveGuesses(playerName, guesses);

            // Display all guesses of this game
            System.out.println("\nYour guesses this game: " + guesses);

            // Ask if the player wants to play again
            playAgain = askPlayAgain(scanner);
        }

        System.out.println("Thanks for playing! Goodbye, " + playerName + "!");
    }

    // Method to print welcome message
    private void printWelcomeMessage() {
        System.out.println("\nHello " + playerName + "! Try to guess the number between 1 and 50.");
        System.out.println("You have " + maxAttempts + " attempts. Good luck!\n");
    }

    // Method to get a valid number from the player
    private int getGuess(Scanner scanner) {
        while (true) {
            try {
                int guess = Integer.parseInt(scanner.nextLine());
                if (guess < 1 || guess > 50) {
                    System.out.println("Please enter a number between 1 and 50.");
                } else {
                    return guess;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a valid integer.");
            }
        }
    }

    // Method to check the guess and provide feedback
    private boolean checkGuess(int guess, Integer previousGuess) {
        if (guess == numberToGuess) {
            System.out.println("Congratulations! You guessed the number!");
            return true;
        } else if (guess < numberToGuess) {
            System.out.println("Too low!");
        } else {
            System.out.println("Too high!");
        }

        // Warmer/Colder feedback
        if (previousGuess != null) {
            int prevDiff = Math.abs(numberToGuess - previousGuess);
            int currDiff = Math.abs(numberToGuess - guess);
            if (currDiff < prevDiff) {
                System.out.println("You're getting warmer!");
            } else if (currDiff > prevDiff) {
                System.out.println("You're getting colder!");
            } else {
                System.out.println("Same distance as before.");
            }
        }
        return false;
    }

    // Method to display the result of the game
    private void printResult(boolean guessed, int attempts) {
        if (guessed) {
            System.out.println("You guessed the number in " + attempts + " attempts.");
        } else {
            System.out.println("Sorry, you've used all attempts. The number was: " + numberToGuess);
        }
    }

    // Method to ask the player if they want to play again
    private boolean askPlayAgain(Scanner scanner) {
        while (true) {
            System.out.print("\nDo you want to play again? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            if (response.equals("y") || response.equals("yes")) {
                System.out.println("\nStarting a new game...\n");
                return true;
            } else if (response.equals("n") || response.equals("no")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter 'y' or 'n'.");
            }
        }
    }
}