package com.university.main;

import com.university.model.Student;
import com.university.service.AdmissionService;
import com.university.service.CSVFileService;
import com.university.service.CSVReadService;
import com.university.service.RankService;

import java.util.List;
import java.util.Scanner;

public class MainApp {

    private static final Scanner sc = new Scanner(System.in);
    private static final AdmissionService admissionService = new AdmissionService();
    private static final CSVFileService csvFileService = new CSVFileService();
    private static final CSVReadService csvReadService = new CSVReadService();
    private static final RankService rankService = new RankService();

    public static void main(String[] args) {
        System.out.println("===== University Admission Scoring Engine =====");
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt();
            switch (choice) {
                case 1 -> addStudentFlow();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> showRanks();
                case 5 -> deleteAllData();
                case 0 -> running = false;
                default -> System.err.println("Invalid choice!");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n1. Add student & save");
        System.out.println("2. View all students");
        System.out.println("3. Search student by name");
        System.out.println("4. Show ranked list");
        System.out.println("5. Delete ALL student data");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private static void addStudentFlow() {
        Student s = new Student();
        System.out.print("Enter name: ");
        s.setName(sc.nextLine().trim());
        System.out.print("Enter 10th marks (600): ");
        s.setMarks10(readDouble());
        System.out.print("Enter 12th marks (1000): ");
        s.setMarks12(readDouble());
        System.out.print("Enter entrance score (100): ");
        s.setEntranceScore(readDouble());
        System.out.print("Enter category (General/OBC/SC/ST): ");
        s.setCategory(sc.nextLine().trim());

        admissionService.evaluateStudent(s);

        System.out.printf("\n%-5s %-20s %-7s %-7s %-9s %-10s %-7s %-12s %-25s\n",
                "ID","Name","10th","12th","Entrance","Category","Score","Status","Course");
        printStudentRow(s);

        try {
            csvFileService.appendStudentToCSV(s);
            System.out.println("✅ Student saved.");
        } catch (Exception e) {
            System.err.println("❌ Error saving student: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        List<Student> list = csvReadService.readAllStudents();
        if (list.isEmpty()) {
            System.out.println("No students to show.");
            return;
        }
        System.out.printf("\n%-5s %-20s %-7s %-7s %-9s %-10s %-7s %-12s %-25s\n",
                "ID","Name","10th","12th","Entrance","Category","Score","Status","Course");
        list.forEach(MainApp::printStudentRow);
    }

    private static void searchStudent() {
        System.out.print("Enter name to search: ");
        String query = sc.nextLine().trim().toLowerCase();
        List<Student> list = csvReadService.readAllStudents();
        boolean found = false;
        for (Student s : list) {
            if (s.getName().toLowerCase().contains(query)) {
                if (!found) {
                    System.out.printf("\n%-5s %-20s %-7s %-7s %-9s %-10s %-7s %-12s %-25s\n",
                            "ID","Name","10th","12th","Entrance","Category","Score","Status","Course");
                }
                printStudentRow(s);
                found = true;
            }
        }
        if (!found) System.out.println("No student found.");
    }

    private static void showRanks() {
        List<Student> list = csvReadService.readAllStudents();
        if (list.isEmpty()) {
            System.out.println("No students to rank.");
            return;
        }
        ((RankService) rankService).rankByScoreDescending(list);
        System.out.printf("\n%-5s %-20s %-7s %-12s\n", "Rank", "Name", "Score", "Status");
        int rank = 1;
        for (Student s : list) {
            System.out.printf("%-5d %-20s %-7.2f %-12s\n", rank++, s.getName(), s.getFinalScore(), s.getStatus());
        }
    }

    private static void deleteAllData() {
        try {
            csvFileService.deleteAllData();
            System.out.println("✅ All data deleted.");
        } catch (Exception e) {
            System.err.println("❌ Error deleting data: " + e.getMessage());
        }
    }

    private static void printStudentRow(Student s) {
        System.out.printf("%-5d %-20s %-7.2f %-7.2f %-9.2f %-10s %-7.2f %-12s %-25s\n",
                s.getId(), s.getName(), s.getMarks10(), s.getMarks12(),
                s.getEntranceScore(), s.getCategory(), s.getFinalScore(),
                s.getStatus(), s.getSuggestedCourse());
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.err.print("Invalid integer! Try again: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (Exception e) {
                System.err.print("Invalid number! Try again: ");
            }
        }
    }
}