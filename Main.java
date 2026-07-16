import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====== AI Sentiment Analyzer ======");

        System.out.print("Enter a sentence: ");

        String text = sc.nextLine();

        String result = SentimentAnalyzer.analyze(text);

        System.out.println("\nPrediction : " + result);

        sc.close();
    }
}