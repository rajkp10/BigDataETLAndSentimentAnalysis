package org.example.reader;

import org.example.model.News;

import java.io.IOException;
import java.util.List;

/**
 * interface for reut reader
 */
public interface IReutReader {
    public String readFile(String fileName) throws IOException;
    public String extractText(String reuter, String tag);
    public List<News> extractNews(String reuters);
}
