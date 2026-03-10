import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        Dictionary dictionary = new Dictionary();

        FileManager fileManager = new FileManager();
        fileManager.loadWordsFromFile("words.txt", dictionary);

        SearchEngine searchEngine = new SearchEngine(dictionary);

        SwingUtilities.invokeLater(() -> {
            new DictionaryGUI(searchEngine);
        });
    }
}