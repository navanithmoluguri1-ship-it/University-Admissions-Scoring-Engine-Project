package com.university.service;

import com.university.model.Student;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVReadService {
    private final CSVFileService csvFileService = new CSVFileService();

    public List<Student> readAllStudents() {
        List<Student> list = new ArrayList<>();
        File file = new File(csvFileService.getFileName());
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirst = true;
            while ((line = br.readLine()) != null) {
                if (isFirst) { isFirst = false; continue; }
                String[] data = line.split(",", -1);
                if (data.length < 9) continue;

                Student s = new Student();
                s.setId(Integer.parseInt(data[0]));
                s.setName(data[1]);
                s.setMarks10(Double.parseDouble(data[2]));
                s.setMarks12(Double.parseDouble(data[3]));
                s.setEntranceScore(Double.parseDouble(data[4]));
                s.setCategory(data[5]);
                s.setFinalScore(Double.parseDouble(data[6]));
                s.setStatus(data[7]);
                s.setSuggestedCourse(data[8]);
                list.add(s);
            }
        } catch (Exception e) {
            System.err.println("Error reading CSV: " + e.getMessage());
        }

        return list;
    }
}