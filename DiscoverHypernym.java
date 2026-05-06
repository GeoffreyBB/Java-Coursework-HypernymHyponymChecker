import java.io.File;
import java.io.IOException;
import java.rmi.UnexpectedException;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * This class is the main class of the program. It receives the path and the lemma as arguments. Then proceeds to
 * dictate the flow of the program.
 */
public class DiscoverHypernym {

    /**
     * This is the main method of the program. It receives the path, and the lemma as arguments.
     * @param args The path and the lemma.
     * @throws IOException If the path is invalid.
     */
    public static void main(String[] args) throws IOException {
        //check the number of arguments
        if (args.length < 2) {
            throw new UnexpectedException("Please provide a path and a lemma");
        }

        //assigns the arguments to variables
        String corpusDirectoryPath = args[0];
        String lemma = constructLemma(args);

        //allocates the files in the directory
        File corpusDirectory = new File(corpusDirectoryPath);
        File[] corpusFiles = corpusDirectory.listFiles();

        //checks the patterns
        PatternChecker checker = new PatternChecker();
        PatternChecker.addChecks(checker);
        //new storage for the hypernyms
        HypernymStorage tracker = new HypernymStorage();

        //reads the files
        if (corpusFiles == null) {
            throw new UnexpectedException("Please provide a valid path with files");
        } else {
            ReadFile readFile = new ReadFile();
            for (File file : corpusFiles) {
                readFile.readFile(file, lemma, checker, tracker);
            }
        }

        //prints the hypernyms
        print(tracker.getHypernyms(), lemma);
    }

    /**
     * This method constructs the lemma from the arguments.
     * @param args The arguments.
     * @return The lemma.
     */
    private static String constructLemma(String[] args) {
        StringBuilder lemmaBuilder = new StringBuilder(args[1]);
        for (int i = 2; i < args.length; i++) {
            lemmaBuilder.append(" ").append(args[i]);
        }
        return lemmaBuilder.toString().toLowerCase();
    }

    /**
     * This method prints the hypernyms.
     * @param hypernyms The hypernyms that have been found.
     * @param lemma The lemma.
     */
    public static void print(Map<String, Integer> hypernyms, String lemma) {
        Map<String, Integer> sorted = hypernyms.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry.comparingByKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));

        //tracks if no hypernyms have been found
        boolean appearsFlag = false;
        for (Map.Entry<String, Integer> entry : sorted.entrySet()) {
            appearsFlag = true;
            if (!entry.getKey().equals(lemma)) {
                System.out.println(entry.getKey() + ": (" + entry.getValue() + ")");
            }
        }
        if (!appearsFlag) {
            System.out.println("The lemma doesn't appear in the corpus.");
        }
    }
}