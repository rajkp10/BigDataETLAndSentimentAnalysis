package org.example;

import org.example.persistance.NewsRepository;
import org.example.reader.IReutReader;
import org.example.reader.ReutReader;
import org.example.model.News;
import org.example.utils.Constants;

import java.io.IOException;
import java.util.List;

/**
 * Driver class for Problem 1A
 */
public class Problem1A {
    public static void main(String[] args) throws IOException {
        IReutReader reader = new ReutReader();
        // read the content from file
        String content = reader.readFile(Constants.REUT_FILE);

        // extract all news from the content
        List<News> newsList = reader.extractNews(content);

        NewsRepository newsRepository = new NewsRepository();
        // save the news in mongodb
        newsRepository.saveAll(newsList);
    }
}