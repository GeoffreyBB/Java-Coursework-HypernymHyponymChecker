import java.util.regex.Matcher;

/**
 * The Especially class is an extension of the HearstPattern class.
 */
public class Especially extends HearstPattern {

    /**
     * The pattern method returns a string that represents the regex pattern for the Especially class.
     * @return a string that represents the regex pattern for the Especially class.
     */
    public String pattern() {
        return "(<np>[^>]*</np>) ?,? especially "
                + "(<np>[^>]*</np>( ?,? <np>[^>]*</np>)* ?,? ?((and|or) ?<np>[^>]*</np>)*)";
    }

    /**
     * The specificMatch method returns a string that represents the hypernym for the Especially class.
     * @param matcher the matcher object that contains the hypernym.
     * @return a string that represents the hypernym for the Especially class.
     */
    public String specificMatch(Matcher matcher) {
        return matcher.group(1);
    }
}
