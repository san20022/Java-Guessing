import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {
    public static void saveGuesses(String playerName, ArrayList<Integer> guesses) {
        try {
            FileWriter writer = new FileWriter("guess_history.txt", true);
            writer.write("Player: " + playerName + "\n");
            writer.write("Guesses: " + guesses + "\n");
            writer.write("-------------------------\n");
            writer.close();
            System.out.println("Your guesses have been saved to guess_history.txt");
        } catch (IOException e) {
            System.out.println("An error occurred while saving guesses.");
            e.printStackTrace();
        }
    }
}