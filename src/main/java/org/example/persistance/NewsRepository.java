package org.example.persistance;

import com.mongodb.client.*;
import com.mongodb.client.result.InsertManyResult;
import org.bson.Document;
import org.bson.types.ObjectId;
import org.example.model.News;
import org.example.utils.Constants;

import java.util.ArrayList;
import java.util.List;

/**
 * news repository class to save the data in MongoDB
 */
public class NewsRepository {
    /**
     * save method to save the documents in database
     * @param newsList - list of all news articles
     */
    public void saveAll(List<News> newsList){
        // connect to mongodb
        try (MongoClient mongoClient = MongoClients.create(Constants.URI)) {
            // get the database
            MongoDatabase database = mongoClient.getDatabase(Constants.DATABASE);
            // get the collection
            MongoCollection<Document> collection = database.getCollection(Constants.COLLECTION);

            // insert the news in database
            InsertManyResult result = collection.insertMany(newsList);
            // print message after documents are inserted
            System.out.println(result.getInsertedIds().size() + " documents inserted.");
        }
    }

    /**
     * getTitles method to get all news titles from database
     * @return
     */
    public List<String> getTitles(){
        // connect to mongodb
        try(MongoClient mongoClient = MongoClients.create(Constants.URI)){
            // get the database
            MongoDatabase database = mongoClient.getDatabase(Constants.DATABASE);
            // get the collection
            MongoCollection<Document> collection = database.getCollection(Constants.COLLECTION);

            // get all the news articles from database
            FindIterable<Document> documentList = collection.find();

            // initialize a list of strings for titles
            List<String> titles = new ArrayList<>();
            // add titles to the list of titles
            documentList.forEach(document -> {
                titles.add(document.get("title").toString());
            });

            // return all the titles
            return titles;
        }
    }
}
