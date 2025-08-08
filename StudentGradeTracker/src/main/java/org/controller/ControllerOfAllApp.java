package org.controller;

import org.entity.Student;
import org.repository.StudentRepository;
import org.studentmanager.StudentManager;

import java.util.Scanner;

public class ControllerOfAllApp {
    private final Scanner scanner = new Scanner(System.in);
    private final StudentRepository studentRep = new StudentRepository();
    private final StudentManager studentManager = new StudentManager(studentRep);

    public void start() {

        System.out.println("Hello youre welcome to Student Grade Tracker!!!");
        while (true) {
            System.out.println("What you wanna do?");
            System.out.println("1. Add Student\n2. Remove Student by ID\n3. View All Students\n4. View All Students By Score\n5. Change student by ID\n6. Exit");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> studentRep.addStudent();
                case "2" -> {
                    System.out.println("Which student do you want to remove?");
                    int ID = scanner.nextInt();
                    scanner.nextLine();
                    studentRep.removeStudentByID(ID);
                }
                case "3" -> studentRep.printAllStudents();
                case "4" -> studentRep.printAllStudentByScore();
                case "5" -> {
                    System.out.println("Which student do you want to change?");
                    int ID = scanner.nextInt();
                    scanner.nextLine();
                    studentManager.changeStudentByID(ID);
                }
                case "6" -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> {
                    throw new IllegalStateException("Unexpected value: " + choice);
                }
            }
        }
    }
}
