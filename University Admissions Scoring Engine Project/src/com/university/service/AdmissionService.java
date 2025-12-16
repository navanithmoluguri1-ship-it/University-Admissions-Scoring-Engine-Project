package com.university.service;

import com.university.model.Student;

public class AdmissionService {

    private static int ID_COUNTER = 1;

    public double calculateScore(Student s) {
        double tenthPercent = (s.getMarks10() / 600.0) * 100;
        double interPercent = (s.getMarks12() / 1000.0) * 100;
        double entrancePercent = (s.getEntranceScore() / 100.0) * 100;

        double score = tenthPercent * 0.2 + interPercent * 0.3 + entrancePercent * 0.5;

        String cat = s.getCategory().trim().toUpperCase();
        if (cat.equals("SC") || cat.equals("ST")) score += 5;
        else if (cat.equals("OBC")) score += 3;

        if (score > 100) score = 100;
        return score;
    }

    public String determineStatus(double score) {
        return score >= 60.0 ? "SELECTED" : "NOT SELECTED";
    }

    public String suggestCourse(double score) {
        if (score >= 85) return "Computer Science Engineering";
        if (score >= 70) return "Electronics Engineering";
        if (score >= 60) return "Mechanical Engineering";
        return "Diploma / Polytechnic";
    }

    public void evaluateStudent(Student s) {
        s.setId(ID_COUNTER++);
        double fs = calculateScore(s);
        s.setFinalScore(fs);
        s.setStatus(determineStatus(fs));
        s.setSuggestedCourse(suggestCourse(fs));
    }
}