import java.util.regex.Matcher;

/**
 * The SuchNPAs class is an extension of the HearstPattern class.
 */
public class SuchNPAs extends HearstPattern {

    /**
     * The pattern method returns a string that represents the regex pattern for the SuchNPAs class.
     * @return a string that represents the regex pattern for the SuchNPAs class.
     */
    public String pattern() {
        return "such (<np>[^>]*</np>) as (<np>[^>]*</np>( ?,? <np>[^>]*</np>)*? ?,? ?(( ?and| ?or) <np>[^>]*</np>)*)";
    }

    /**
     * The specificMatch method returns a string that represents the hypernym for the SuchNPAs class.
     * @param matcher the matcher object that contains the hypernym.
     * @return a string that represents the hypernym for the SuchNPAs class.
     */
    public String specificMatch(Matcher matcher) {
        return matcher.group(1);
    }
}
