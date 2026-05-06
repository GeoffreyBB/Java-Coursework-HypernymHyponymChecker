import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;

/**
 * The PatternChecker class is used to check a sentence against a list of Hearst Patterns.
 */
public class PatternChecker {
    private List<HearstPattern> patterns;

    /**
     * Constructor for PatternChecker.
     */
    public PatternChecker() {
        this.patterns = new ArrayList<HearstPattern>();
    }

    /**
     * Adds a HearstPattern to the list of patterns.
     * @param pattern The HearstPattern to be added.
     */
    public void add(HearstPattern pattern) {
        patterns.add(pattern);
    }

    /**
     * This method adds the patterns to the checker.
     * @param checker The checker.
     */
    public static void addChecks(PatternChecker checker) {
        checker.add(new Especially()); //0
        checker.add(new Including()); //1
        checker.add(new SuchAs()); //2
        checker.add(new SuchNPAs()); //3
        checker.add(new WhichIs()); //4
    }

    /**
     * Checks a paragraph against the list of patterns, and returns the pattern matches.
     * @param paragraph The sentence to be checked.
     * @return A list of MatchCheck objects.
     */
    public List<MatchCheck> check(String paragraph) {
        List<MatchCheck> matches = new ArrayList<MatchCheck>();
        for (HearstPattern pattern : patterns) {
            //matches the pattern against the paragraph
            Matcher matcher = pattern.getPattern().matcher(paragraph);
            while (matcher.find()) {
                matches.add(new MatchCheck(matcher.group(), pattern));
            }
        }
        return matches;
    }
}
