package com.university.service;

import com.university.model.Student;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CSVFileService {

    private static final String FILE_NAME =
            System.getProperty("user.dir") + "\\output.csv";
    private static final String HEADER = "ID,Name,10th,12th,Entrance,Category,Score,Status,Course";

    public void appendStudentToCSV(Student s) throws IOException {
        File file = new File(FILE_NAME);
        boolean needsHeader = !file.exists();
        try (FileWriter fw = new FileWriter(file, true)) {
            if (needsHeader) fw.append(HEADER).append("\n");
            fw.append(s.toCSVLine()).append("\n");
        }
    }

    public void deleteAllData() throws IOException {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (FileWriter fw = new FileWriter(file)) {
                fw.write("");
            }
        }
    }

    public String getFileName() { return FILE_NAME; }
}