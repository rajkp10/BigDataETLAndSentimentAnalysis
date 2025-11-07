package org.example;

import org.example.analysis.SentimentAnalysis;
import org.example.model.News;
import org.example.persistance.NewsRepository;
import org.example.reader.IReutReader;
import org.example.reader.ReutReader;
import org.example.utils.Constants;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Driver class for Problem 3
 */
public class Problem3 {
    public static void main(String[] args) throws IOException {
        NewsRepository newsRepository = new NewsRepository();
        // extract all news from the mongodb collection
        List<String> titleList = newsRepository.getTitles();

        SentimentAnalysis analysis = new SentimentAnalysis();
        // call the function to do the sentiment analysis
        analysis.doSentimentAnalysis(titleList);
    }
}
