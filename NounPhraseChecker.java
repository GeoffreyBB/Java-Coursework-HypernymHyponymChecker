import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * This class checks if the word is a noun phrase, and is applicable to be a hypernym, or a hyponym.
 */
public class NounPhraseChecker {
    private final Pattern pattern;

    /**
     * Constructor for the NounPhraseCheck class.
     */
    public NounPhraseChecker() {
        this.pattern = Pattern.compile("<np>[^>]*</np>");
    }

    /**
     * The nounPhraseCheck method checks if the word is a noun phrase.
     * @param paragraph the paragraph to be checked.
     * @param lemma the word to be checked.
     * @return true if the word is a noun phrase, false otherwise.
     */
    public boolean lemmaCheck(String paragraph, String lemma) {
        Pattern lemmaPattern = Pattern.compile("<np>" + Pattern.quote(lemma) + "</np>");
        Matcher matcher = lemmaPattern.matcher(paragraph);
        while (matcher.find()) {
            return true;
        }
        return false;
    }
}
