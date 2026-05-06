import java.util.regex.Matcher;

/**
 * The SuchAs class is an extension of the HearstPattern class.
 */
public class SuchAs extends HearstPattern {

    /**
     * The pattern method returns a string that represents the regex pattern for the SuchAs class.
     * @return a string that represents the regex pattern for the SuchAs class.
     */
    public String pattern() {
        return " ?(<np>[^>]*</np>) ?,? such as "
                + "(<np>[^>]*</np>( ?, <np>[^>]*</np>)* ?,? ?((and|or) ?<np>[^>]*</np>)*)";
    }

    /**
     * The specificMatch method returns a string that represents the hypernym for the SuchAs class.
     * @param matcher the matcher object that contains the hypernym.
     * @return a string that represents the hypernym for the SuchAs class.
     */
    public String specificMatch(Matcher matcher) {
        return matcher.group(1);
    }
}
