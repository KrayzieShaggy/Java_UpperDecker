import java.io.*;
import java.util.Random;

public class RandomText {
    public static void main(String[] args){
        Random random = new Random();

        // Length of random text (can adjust number to any whole number)
        int textLength = 100;

        // Characters allowed to be used
        String characters = "abcdefghijklmnopqrstuvwxyz., ";
        StringBuilder textBuilder = new StringBuilder();

        //Create random string
        for (int i =0; i < textLength; i++) {
            int index = random.nextInt(characters.length());
            char c = characters.charAt(index);
            textBuilder.append(c);
        }
        String randomText = textBuilder.toString();

        // Write to a file
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("randomText.txt"))) {
            writer.write(randomText);
            System.out.println("\nRandom text save to randomText.txt");
        } catch (IOException e) {
            System.out.println("Error writing to file");
        }

        // Read text from file
        StringBuilder readBuilder = new StringBuilder();
        try(BufferedReader reader = new BufferedReader(new FileReader("randomText.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                readBuilder.append(line).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Error reading file");
        }

        // Convert text file into a single string
        String readText = readBuilder.toString();

        // Remove spaces
        String noSpaces = randomText.replace(" ", "");

        // Print text before spaces removed
        System.out.println("\nText with spaces:");
        System.out.println(readText);

        // Print text after spaces are removed
        System.out.println("\nText after removing spaces:");
        System.out.println(noSpaces);

    }
}
