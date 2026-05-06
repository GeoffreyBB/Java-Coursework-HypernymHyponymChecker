import java.util.regex.Matcher;

/**
 * The WhichIs class is an extension of the HearstPattern class.
 */
public class WhichIs extends HearstPattern {

    /**
     * The pattern method returns a string that represents the regex pattern for the WhichIs class.
     * @return a string that represents the regex pattern for the WhichIs class.
     */
    public String pattern() {
        return "(<np>[^>]*</np>) ?,? which is ((an example( of)?|a kind( of)?|a class( of)?)? ?<np>[^>]*</np>)";
    }

    /**
     * The specificMatch method returns a string that represents the hypernym for the WhichIs class.
     * @param matcher the matcher object that contains the hypernym.
     * @return a string that represents the hypernym for the WhichIs class.
     */
    public String specificMatch(Matcher matcher) {
        return matcher.group(1);
    }
}
