import java.util.ArrayList;
import java.util.List;

public class Word {

    private String word;
    private String definition;

    private List<String> synonyms;
    private List<String> antonyms;
    private List<String> examples;

    public Word(String word, String definition) {
        this.word = word;
        this.definition = definition;

        synonyms = new ArrayList<>();
        antonyms = new ArrayList<>();
        examples = new ArrayList<>();
    }

    public String getWord() {
        return word;
    }

    public String getDefinition() {
        return definition;
    }

    public void addSynonym(String synonym) {
        synonyms.add(synonym);
    }

    public void addAntonym(String antonym) {
        antonyms.add(antonym);
    }

    public void addExample(String example) {
        examples.add(example);
    }
}