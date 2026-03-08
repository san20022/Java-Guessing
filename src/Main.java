import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GuessingGame game = new GuessingGame();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Guess the Number Game!");
        System.out.print("Enter your name: ");
        String playerName = scanner.nextLine();

        game.setPlayerName(playerName);
        game.playGame();

        scanner.close();
    }
}