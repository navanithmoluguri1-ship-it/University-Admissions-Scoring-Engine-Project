package com.university.model;

public class Student {
    private int id;
    private String name;
    private double marks10;
    private double marks12;
    private double entranceScore;
    private String category;

    private double finalScore;
    private String status;
    private String suggestedCourse;

    public Student() {}

    public Student(int id, String name, double marks10, double marks12, double entranceScore, String category) {
        this.id = id;
        this.name = name;
        this.marks10 = marks10;
        this.marks12 = marks12;
        this.entranceScore = entranceScore;
        this.category = category;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getMarks10() { return marks10; }
    public void setMarks10(double marks10) { this.marks10 = marks10; }

    public double getMarks12() { return marks12; }
    public void setMarks12(double marks12) { this.marks12 = marks12; }

    public double getEntranceScore() { return entranceScore; }
    public void setEntranceScore(double entranceScore) { this.entranceScore = entranceScore; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getFinalScore() { return finalScore; }
    public void setFinalScore(double finalScore) { this.finalScore = finalScore; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getSuggestedCourse() { return suggestedCourse; }
    public void setSuggestedCourse(String suggestedCourse) { this.suggestedCourse = suggestedCourse; }

    // CSV representation
    public String toCSVLine() {
        return String.format("%d,%s,%.2f,%.2f,%.2f,%s,%.2f,%s,%s",
                id, escapeComma(name), marks10, marks12, entranceScore,
                escapeComma(category), finalScore, status, escapeComma(suggestedCourse));
    }

    private String escapeComma(String s) {
        if (s == null) return "";
        return s.replace(",", ";");
    }
}