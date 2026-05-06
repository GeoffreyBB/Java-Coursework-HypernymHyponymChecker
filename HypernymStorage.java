import java.util.HashMap;
import java.util.Map;

/**
 * The HypernymStorage class is used to store the hypernyms of a given word.
 */
public class HypernymStorage {
    private Map<String, Integer> hypernymsTrack;

    /**
     * Constructor for HypernymStorage.
     */
    public HypernymStorage() {
        this.hypernymsTrack = new HashMap<>();
    }

    /**
     * Adds a hypernym to the hypernymsTrack.
     * @param hypernym The hypernym to be added.
     */
    public void addHypernym(String hypernym) {
        hypernymsTrack.put(hypernym, hypernymsTrack.getOrDefault(hypernym, 0) + 1);
    }

    /**
     * Returns the map of all the hypernyms that have been found.
     * @return The hypernymsTrack.
     */
    public Map<String, Integer> getHypernyms() {
        return hypernymsTrack;
    }
}
