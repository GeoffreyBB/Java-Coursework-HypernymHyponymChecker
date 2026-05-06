import java.io.File;
import java.io.FileInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * The ReadFile class is used to read a file and find the hypernyms of a given word.
 */
public class ReadFile {
    /**
     * Constructor for ReadFile.
     */
    public ReadFile() {
        PatternChecker patternChecker = new PatternChecker();
    }

    /**
     * The readFile method reads a file and finds the hypernyms of a given lemma.
     * @param file The file to be read.
     * @param lemma The lemma's hypernyms to be found.
     * @param checker The pattern checker.
     * @param tracker The hypernym storage.
     * @return The hypernyms of the lemma.
     * @throws IOException If the file is invalid.
     */
    public Map<String, Integer> readFile(File file, String lemma, PatternChecker checker, HypernymStorage tracker)
            throws IOException {
        Map<String, Integer> hypernyms = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file)))) {
            //splits the text up into appropriate paragraphs
            String text = reader.lines().collect(Collectors.joining("\n"));
            text = text.toLowerCase();
            String[] paragraph = text.split("\\n\\s*\\n");

            //delegates tasks to various methods
            NounPhraseChecker nounPhraseChecker = new NounPhraseChecker();
            for (int i = 0; i < paragraph.length; i++) {
                List<String[]> hypernymArray = readParagraph(paragraph[i], lemma, checker, nounPhraseChecker);
                if (hypernymArray != null) {
                    for (String[] hypernymGroup : hypernymArray) {
                        for (String hypernym : hypernymGroup) {
                            tracker.addHypernym(hypernym);
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return hypernyms;
    }

    /**
     * This method reads each paragraph of a file.
     *
     * @param paragraph The paragraph to be read
     * @param lemma     The lemma's hypernyms to be found
     * @param checker   The pattern checker
     * @param nPC       The noun phrase checker
     * @return The hypernyms of the lemma
     */
    public static List<String[]> readParagraph(String paragraph, String lemma,
                                               PatternChecker checker, NounPhraseChecker nPC) {
        boolean flag = false;
        List<String[]> hypernyms = new ArrayList<>();
        //check if the paragraph contains the lemma
        if (nPC.lemmaCheck(paragraph, lemma)) {
            //check the paragraph for patterns
            List<MatchCheck> matches = checker.check(paragraph);
            for (MatchCheck match : matches) {
                HearstPattern pattern = match.getPattern();
                //if the pattern is not null, add the hypernym to the list
                if (pattern != null) {
                    hypernyms.add(pattern.getHypernym(match.getChecked(), lemma));
                    flag = true;
                }
            }
        }
        if (flag) {
            return hypernyms;
        } else {
            return null;
        }
    }
}
