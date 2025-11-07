package org.example.analysis;

import org.example.model.Row;
import org.example.operations.FileOperations;
import org.example.operations.IFileOperations;
import org.example.utils.Constants;

import java.io.IOException;
import java.util.*;

/**
 * class to do semantic analysis
 */
public class SentimentAnalysis {
    /**
     * method to perform sentiment analysis
     * @param titleList - list of all titles from all news
     * @throws IOException
     */
    public void doSentimentAnalysis(List<String> titleList) throws IOException {
        IFileOperations fileOperations = new FileOperations();
        // positive words array
        String[] positiveWords = fileOperations.readFile(Constants.POSITIVE_WORDS_FILE).split("\\s+");
        // negative words array
        String[] negativeWords = fileOperations.readFile(Constants.NEGATIVE_WORDS_FILE).split("\\s+");

        // create a table to store in csv file
        List<Row> table = new ArrayList<>();
        int articleNumber = 0;
        for(String title: titleList){
            articleNumber++;
            int score = 0;
            title = title.replaceAll("\"", "");

            // get bagOfWords from a title
            Map<String, Integer> bagOfWords = getBagOfWords(title);

            // create list for matching words
            List<String> match = new ArrayList<>();
            for(Map.Entry<String, Integer> entry: bagOfWords.entrySet()){
                String word = entry.getKey();
                int count = entry.getValue();
                // if word is positive add to match and increment the score
                if(Arrays.stream(positiveWords).anyMatch(word.toLowerCase()::equals)){
                    match.add(word);
                    score += count;
                }
                // else if word is negative add to match and decrement the score
                else if(Arrays.stream(negativeWords).anyMatch(word.toLowerCase()::equals)){
                    match.add(word);
                    score -= count;
                }
            }

            // if score is positive add polarity positive
            if(score > 0){
                table.add(new Row(articleNumber, title, match, score, Constants.POLARITY_POSITIVE));
            }
            // else if score is negative add polarity negative
            else if (score < 0) {
                table.add(new Row(articleNumber, title, match, score, Constants.POLARITY_NEGATIVE));
            }
            // else add polarity neutral
            else{
                table.add(new Row(articleNumber, title, match, score, Constants.POLARITY_NEUTRAL));
            }
        }

        fileOperations.saveCSVFile(table, "./src/main/java/org/example/data/sentiment_analysis_result.csv");
    }

    /**
     * getBagOfWords method to create a bag of words
     * @param title - news title
     * @return - hashMap of words and occurance
     */
    private static Map<String, Integer> getBagOfWords(String title) {
        // extract words from the title
        String[] words = title
                .replaceAll("\n", " ")
                .replaceAll("\\p{Punct}","")
                .split("\\s+");

        // initialize a hashMap to store words
        Map<String, Integer> bagOfWords = new HashMap<>();
        for(String word: words){
            // if bag of words contains the word
            if(bagOfWords.containsKey(word)){
                // increment the count
                int count = bagOfWords.get(word) + 1;
                bagOfWords.put(word,count);
            }
            // else add new key-value pair in bag of words
            else{
                bagOfWords.put(word, 1);
            }
        }

        // return the bag of words
        return bagOfWords;
    }
}
