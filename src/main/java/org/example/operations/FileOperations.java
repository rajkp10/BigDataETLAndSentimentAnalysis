package org.example.operations;

import org.example.model.Row;
import org.example.operations.IFileOperations;

import java.io.*;
import java.util.List;

/**
 * implementation class for file operations
 */
public class FileOperations implements IFileOperations {
    /**
     * method to read content from a file
     * @param fileName - name of file
     * @return - content of file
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
        while ((line = bufferedReader.readLine()) != null) {
            // append the line to string
            sb.append(line).append(" ");
        }

        // return the created string
        return sb.toString();
    }

    /**
     * method to save output in csv file
     * @param table - content to store in file
     * @param fileName - name of file to store the content
     * @throws IOException
     */
    @Override
    public void saveCSVFile(List<Row> table, String fileName) throws IOException {
        File file = new File(fileName);
        FileWriter fileWriter = new FileWriter(file);
        StringBuilder sb = new StringBuilder();

        sb.append("News#").append(",").append("Title Content").append(",").append("match").append(",").append("score").append(",").append("Polarity").append("\n");
        for (Row row : table) {
            // append the article number
            sb.append(row.getArticleNumber()).append(",");
            // append the news title
            sb.append("\"").append(row.getTitle()).append("\"").append(",");
            sb.append("\"");
            // append the match words
            for (String match : row.getMatch()) {
                sb.append(match).append(", ");
            }
            sb.append("\"");
            // if no match words found
            if(row.getMatch().isEmpty()){
                // remove the space
                sb.replace(sb.length()-3, sb.length(), ",");
            }else{
                // remove the space
                sb.replace(sb.length()-3, sb.length()-1, "");
            }
            // append the score
            sb.append(",").append(row.getScore()).append(",");
            // append the polarity
            sb.append(row.getPolarity()).append("\n");
        }
        // write the created string to file
        fileWriter.write(sb.toString());
        fileWriter.close();

        System.out.println("Analysis details added in csv file.");
    }
}
