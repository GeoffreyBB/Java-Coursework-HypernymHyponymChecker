/**
 * The MatchCheck class is used to check which appearance of a pattern has been checked already in a given text.
 */
public class MatchCheck {
    private final String checked;
    private final HearstPattern pattern;

    /**
     * Constructor for the MatchCheck class.
     * @param checked The text that has been checked.
     * @param pattern The pattern that has been checked.
     */
    public MatchCheck(String checked, HearstPattern pattern) {
        this.checked = checked;
        this.pattern = pattern;
    }

    /**
     * Returns the text that has been checked.
     * @return The text that has been checked.
     */
    public String getChecked() {
        return checked;
    }

    /**
     * Returns the pattern that has been checked.
     * @return The pattern that has been checked.
     */
    public HearstPattern getPattern() {
        return pattern;
    }
}
