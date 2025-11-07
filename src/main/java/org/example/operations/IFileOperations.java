package org.example.operations;

import org.example.model.Row;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

/**
 * interface for file operations
 */
public interface IFileOperations {
    public String readFile(String fileName) throws IOException;
    public void saveCSVFile(List<Row> table, String fileName) throws IOException;
}
