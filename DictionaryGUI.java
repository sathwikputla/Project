import javax.swing.*;
import java.awt.*;

public class DictionaryGUI extends JFrame {

    private SearchEngine searchEngine;
    private JTextField searchField;
    private JTextArea resultArea;

    public DictionaryGUI(SearchEngine searchEngine) {

        this.searchEngine = searchEngine;

        setTitle("Dictionary Search Engine");
        setSize(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");

        resultArea = new JTextArea();
        resultArea.setEditable(false);

        JPanel panel = new JPanel();
        panel.add(searchField);
        panel.add(searchButton);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        searchButton.addActionListener(e -> performSearch());

        setVisible(true);
    }

    private void performSearch() {

        String query = searchField.getText();

        Word result = searchEngine.performSearch(query);

        displayResult(result);
    }

    private void displayResult(Word word) {

        if(word == null){
            resultArea.setText("Word not found");
            return;
        }

        resultArea.setText(
            "Word: " + word.getWord() +
            "\n\nDefinition: " + word.getDefinition()
        );
    }
}