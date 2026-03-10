import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class Dictionary {

    private HashMap<String, Word> wordMap;
    private TreeMap<String, Word> sortedWords;

    public Dictionary() {
        wordMap = new HashMap<>();
        sortedWords = new TreeMap<>();
    }

    public void addWord(Word word) {
        wordMap.put(word.getWord().toLowerCase(), word);
        sortedWords.put(word.getWord().toLowerCase(), word);
    }

    public Word searchWord(String word) {
        return wordMap.get(word.toLowerCase());
    }

    public List<String> getAutoSuggestions(String prefix) {
        return sortedWords.keySet()
                .stream()
                .filter(w -> w.startsWith(prefix.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Word> getAllWords() {
        return new ArrayList<>(wordMap.values());
    }
}