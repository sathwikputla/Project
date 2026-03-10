import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class SearchEngine {

    private Dictionary dictionary;

    public SearchEngine(Dictionary dictionary) {
        this.dictionary = dictionary;
    }

    public Word performSearch(String query) {

        if (query == null || query.trim().isEmpty()) {
            return null;
        }

        return dictionary.searchWord(query.trim());
    }

    public List<String> getAutoSuggestions(String prefix) {

        if (prefix == null || prefix.isEmpty()) {
            return new ArrayList<>();
        }

        return dictionary.getAutoSuggestions(prefix);
    }

    public List<Word> searchByDefinition(String keyword) {

        return dictionary.getAllWords()
                .stream()
                .filter(w -> w.getDefinition().toLowerCase()
                .contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}