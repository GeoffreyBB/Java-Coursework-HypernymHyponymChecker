import java.util.regex.Matcher;

/**
 * The Including class is an extension of the HearstPattern class.
 */
public class Including extends HearstPattern {

    /**
     * The pattern method returns a string that represents the regex pattern for the Including class.
     * @return a string that represents the regex pattern for the Including class.
     */
    public String pattern() {
        return "(<np>[^>]*</np>) ?,? including "
                + "(<np>[^>]*</np>( ?,? <np>[^>]*</np>)* ?,? ?((and|or) ?<np>[^>]*</np>)*)";
    }

    /**
     * The specificMatch method returns a string that represents the hypernym for the Including class.
     * @param matcher the matcher object that contains the hypernym.
     * @return a string that represents the hypernym for the Including class.
     */
    public String specificMatch(Matcher matcher) {
        return matcher.group(1);
    }

}