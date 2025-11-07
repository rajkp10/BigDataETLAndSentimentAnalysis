package org.example.model;

import org.bson.Document;

/**
 * news article model class
 */
public class News extends Document {
    private String title;
    private String body;

    /**
     * all argument constructor
     * @param title - title of article
     * @param body - body of article
     */
    public News(String title, String body) {
        this.append("title", title).append("body", body);
    }

    /**
     * title getter method
     * @return - title of article
     */
    public String getTitle() {
        return title;
    }

    /**
     * body getter method
     * @return - title of body
     */
    public String getBody() {
        return body;
    }

    /**
     * Override the toString method
     * @return - custom string
     */
    @Override
    public String toString(){
        return "Title: " + title + "\nBody: " + body;
    }
}
