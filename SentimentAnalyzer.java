import java.util.*;

public class SentimentAnalyzer {

    private static final Set<String> positiveWords = new HashSet<>(Arrays.asList(
            "good", "great", "awesome", "excellent", "happy", "love", "amazing", "nice"));

    private static final Set<String> negativeWords = new HashSet<>(Arrays.asList(
            "bad", "terrible", "sad", "hate", "worst", "poor", "awful"));

    public static String analyze(String text) {

        int score = 0;

        String[] words = text.toLowerCase().split("\\s+");

        for (String word : words) {

            if (positiveWords.contains(word))
                score++;

            if (negativeWords.contains(word))
                score--;
        }

        if (score > 0)
            return "Positive ";

        else if (score < 0)
            return "Negative";

        else
            return "Neutral";
    }

}