package org.example.model;

import java.util.Arrays;
import java.util.List;

/**
 * model class to store the rows in csv file
 */
public class Row {
    private int articleNumber;
    private String title;
    private List<String> match;
    private int score;
    private String polarity;

    /**
     * all argument constructor
     * @param articleNumber - sr number of news
     * @param title - title of news
     * @param match - positive or negative words that matched
     * @param score - score of title
     * @param polarity - polarity of title
     */
    public Row(int articleNumber, String title, List<String> match, int score, String polarity) {
        this.articleNumber = articleNumber;
        this.title = title;
        this.match = match;
        this.score = score;
        this.polarity = polarity;
    }

    /**
     * getter for news number
     * @return - sr number of news
     */
    public int getArticleNumber() {
        return articleNumber;
    }

    /**
     * getter for title
     * @return - title of news
     */
    public String getTitle() {
        return title;
    }

    /**
     * getter for match
     * @return - list of all words that matched
     */
    public List<String> getMatch() {
        return match;
    }

    /**
     * getter for score
     * @return - final score of title
     */
    public int getScore() {
        return score;
    }

    /**
     * getter for polarity
     * @return - polarity of title
     */
    public String getPolarity() {
        return polarity;
    }

    /**
     * Override the toString method
     * @return - custom string
     */
    @Override
    public String toString(){
        return "article: " + articleNumber + "\ntitle: " + title + "\nmatch: " + Arrays.toString(match.toArray()) + "\nscore: " + score + "\nPolarity: " + polarity;
    }
}
