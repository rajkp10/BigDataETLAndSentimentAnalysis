package org.example;

import org.apache.spark.api.java.JavaPairRDD;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;
import org.example.compare.TupleComparator;
import org.example.reader.IReutReader;
import org.example.reader.ReutReader;
import scala.Tuple2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Problem1B {
    /**
     * wordCount method
     * @param content - reut2--009.sgm file content
     * @param stopWords - stop-words.txt content
     */
    private static void wordCount(String content, String stopWords) {
        // remove the tags and punctuation
        content = content.replaceAll("<[^>]+>", "")
                .replaceAll("\\p{Punct}", "");
        String[] lines = content.split("\\n");
        List<String> words = new ArrayList<>();
        for (String line : lines) {
            // split the words from the line
            words.addAll(Arrays.asList(line.split("\\s+")));
        }

        // generate an array of stop words
        String[] stopWordsList = stopWords.split("\\s+");

        // create spark context
        JavaSparkContext sparkContext = new JavaSparkContext("local", "WordCounter");

        // create JavaRDD of words in file
        JavaRDD<String> wordsRDD = sparkContext.parallelize(words);

        // create JavaRDD of stop words
        JavaRDD<String> stopWordsRDD = sparkContext.parallelize(Arrays.asList(stopWordsList));


        JavaRDD<String> lowercaseWordsRDD = wordsRDD.map(String::toLowerCase).filter(word -> !word.isBlank())
                .filter(word -> !word.matches(".*\\d.*")).subtract(stopWordsRDD);

        JavaPairRDD<String, Integer> wordCounts = lowercaseWordsRDD.mapToPair(word -> new Tuple2<>(word, 1))
                .reduceByKey((a, b) -> a + b);

        // total number of unique words
        long uniqueWordsCount = wordCounts.keys().distinct().count();

        TupleComparator comparator = new TupleComparator();
        // find the maximum frequency word
        Tuple2<String, Integer> highestOccurrence = wordCounts.max(comparator);
        // find the minimum frequency word
        Tuple2<String, Integer> lowestOccurrence = wordCounts.min(comparator);

        // print all the tuples
        wordCounts.foreach(tuple -> {
            System.out.println("(" + tuple._1() + ":" + tuple._2() + ")");
        });

        // print number of unique words
        System.out.println("Number of unique words: " + uniqueWordsCount);
        // print highest frequency word
        System.out.println("Highest occurring word: " + highestOccurrence._1() + " (" + highestOccurrence._2() + " times)");
        // print lowest frequency word
        System.out.println("Lowest occurring word: " + lowestOccurrence._1() + " (" + lowestOccurrence._2() + " times)");

        sparkContext.stop();
    }

    /**
     * driver code for problem 1B
     * @param args - 2 file names
     * @throws IOException
     */
    public static void main(String[] args) throws IOException {
        // check if arguments are less than 2
        if(args.length != 2){
            System.out.println("No file selected.");
            System.exit(0);
        }

        // get files from command line
        String fileName = args[0];
        String stopWordFileName = args[1];

        IReutReader reutReader = new ReutReader();
        // read content of reut file
        String content = reutReader.readFile(fileName);
        // read content of stop word file
        String stopWords = reutReader.readFile(stopWordFileName);

        // call the word counter method
        wordCount(content, stopWords);
    }
}
