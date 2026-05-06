import java.util.ArrayList;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * The HearstPattern class is an abstract class that is extended by the four specific Hearst Patterns.
 */
public abstract class HearstPattern {

    /**
     * Returns the pattern of the Hearst Pattern as a pattern object.
     * @return the pattern of the Hearst Pattern.
     */
    public Pattern getPattern() {
        return Pattern.compile(this.pattern());
    }

    /**
     * Returns the pattern of the Hearst Pattern as a string.
     * @return the pattern of the Hearst Pattern.
     */
    public abstract String pattern();

    /**
     * Returns the group of hypernym of the specific Hearst Pattern.
     * @param matcher the matcher object that contains the hypernym.
     * @return the hypernym of the Hearst Pattern.
     */
    public abstract String specificMatch(Matcher matcher);

    /**
     * Returns the hypernym of the Hearst Pattern.
     * @param line the line that contains the Hearst Pattern.
     * @param lemma the word to be checked against.
     * @return the hypernym of the Hearst Pattern.
     */
    public String[] getHypernym(String line, String lemma) {
        Pattern pattern = Pattern.compile(this.pattern());
        Matcher matcher = pattern.matcher(line);
        ArrayList<String> hypernymsArray = new ArrayList<>();
        //finds applicable hypernyms in the corpus
        if (matcher.find()) {
            if (matcher.groupCount() > 0) {
                String hyponym = matcher.group(2);
                String hypernym = matcher.group(1);

                if (this instanceof WhichIs) {
                    String temp = hypernym;
                    hypernym = hyponym;
                    hyponym = temp;

                    //cleaning up the WhichIs groupings
                    hypernym = hypernym.replaceFirst(
                            "^(a class of |a class |a kind of |a kind |an example of |an example )", "");
                }
                if (hypernym != null && hyponym != null) {
                    //tidy-ups the hypernyms & hyponym found in the corpus, & splits the hyponym into individual words.
                    hypernym = hypernym.replaceAll("<np>|</np>|[^a-zA-Z0-9\\s-.]", "");
                    ArrayList<String> cleanedHyponyms = cleanHyponyms(hyponym);
                    //checks if the lemma is in the hyponym, if so, adds the applicable hypernyms to the hypernym array.
                    for (int i = 0; i < cleanedHyponyms.size(); i++) {
                        if (Objects.equals(lemma, cleanedHyponyms.get(i))) {
                            hypernymsArray.add(hypernym);
                        }
                    }
                }
            }
        }
        return hypernymsArray.toArray(new String[0]);
    }

    /**
     * This method sorts the hyponym string array into individual words, and cleans them up.
     * @param hyponym the hyponym string to be cleaned up.
     * @return the cleaned up hyponym string array.
     */
    public ArrayList<String> cleanHyponyms(String hyponym) {
        hyponym = hyponym.toLowerCase();
        String[] hyponyms = hyponym.split("<np>|</np>");
        ArrayList<String> cleanedHyponyms = new ArrayList<>();
        for (int i = 0; i < hyponyms.length; i++) {
            hyponyms[i] = hyponyms[i].replaceAll("[^a-zA-Z0-9\\s-]", "").trim();
            hyponyms[i] = hyponyms[i].replaceAll("(\\band\\b|\\bor\\b)", "").trim();
            hyponyms[i] = hyponyms[i].replaceAll("\\b,\\b", "").trim();
            if (!hyponyms[i].isEmpty()) {
                cleanedHyponyms.add(hyponyms[i]);
            }
        }
        return cleanedHyponyms;
    }
}
