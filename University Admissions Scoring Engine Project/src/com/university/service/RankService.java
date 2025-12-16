package com.university.service;

import com.university.model.Student;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class RankService {
    public void rankByScoreDescending(List<Student> students) {
        Collections.sort(students, Comparator.comparingDouble(Student::getFinalScore).reversed());
    }
}