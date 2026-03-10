import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileManager {

    public void loadWordsFromFile(String filename, Dictionary dictionary) {

        try {

            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(":");

                if (parts.length >= 2) {

                    String word = parts[0].trim();
                    String definition = parts[1].trim();

                    Word newWord = new Word(word, definition);

                    dictionary.addWord(newWord);
                }
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}


