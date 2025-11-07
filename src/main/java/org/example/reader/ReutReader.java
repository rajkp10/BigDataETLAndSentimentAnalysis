package org.example.reader;

import org.example.utils.Constants;
import org.example.model.News;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * ReutReader implementation class
 */
public class ReutReader implements IReutReader {

    /**
     * readFile method to read the content of file
     * @param fileName - path of file
     * @return - list of all news
     * @throws IOException
     */
    @Override
    public String readFile(String fileName) throws IOException {
        File file = new File(fileName);
        FileReader fileReader = new FileReader(file);
        BufferedReader bufferedReader = new BufferedReader(fileReader);
        StringBuilder sb = new StringBuilder();

        String line = "";
        // read the next line from file until null
        while((line = bufferedReader.readLine()) != null){
            // append the line to string
            sb.append(line).append("\n");
        }

        // return the created string
        return sb.toString();
    }

    /**
     * extractText method to extract the text between a tag
     * @param reuter - content between the <Reuters></Reuters>
     * @param tag - tag name
     * @return - extracted text
     */
    @Override
    public String extractText(String reuter, String tag){
        // create the regex pattern to extract the text between a tag
        Pattern textPattern = Pattern.compile("<" + tag + ">(.*?)</" + tag + ">", Pattern.DOTALL);
        Matcher textMatcher = textPattern.matcher(reuter);

        // if pattern is present
        if(textMatcher.find()){
            // extract the text
            String text = textMatcher.group(1);

            // remove the unnecessary words
            text = text
                    .replaceAll("&lt;","")
                    .replaceAll(">","")
                    .replaceAll("&#3;","")
                    .replaceAll("Reuter$", "");

            // return the text
            return text;
        }
        // return blank string
        return "";
    }

    /**
     * extractNews method to extract the news article
     * @param reuters - content from the file provided
     * @return - list of news articles
     */
    @Override
    public List<News> extractNews(String reuters){
        // create the regex pattern to extract the text between the REUTERS tags
        Pattern reuterPattern = Pattern.compile("<REUTERS.*?>(.*?)</REUTERS>", Pattern.DOTALL);
        Matcher reuterMatcher = reuterPattern.matcher(reuters);
        List<News> newsList = new ArrayList<>();

        // if pattern is present
        while (reuterMatcher.find()) {
            // extract the text between the tag
            String reuter = reuterMatcher.group(1);

            // extract the text between the TITLE tag
            String title = extractText(reuter, Constants.TITLE);
            // extract the text between the BODY tag
            String body = extractText(reuter, Constants.BODY);

            // if title and body are blank
            if(title.isBlank() && body.isBlank()){
                // skip the next lines
                continue;
            }
            // add the title and body to news
            newsList.add(new News(title, body));
        }

        // return the list of news
        return newsList;
    }
}
