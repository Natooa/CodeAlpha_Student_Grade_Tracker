package org.studentmanager;

import org.entity.Student;
import org.repository.StudentRepository;

import java.util.Scanner;

import static org.repository.StudentRepository.checkIfStudentIsEmpty;

public class StudentManager {
    private final StudentRepository repo;
    public StudentManager(StudentRepository repo) {
        this.repo = repo;
    }
//    private final StudentRepository repo = new StudentRepository();
    private final Scanner scanner = new Scanner(System.in);

    public void changeStudentByID(int ID) {
        Student student = repo.getStudentByID(ID);
        System.out.println("Changing student with ID " + student.getID());
        System.out.println("What you want to change?");
        System.out.println("1. Change name\n2. Change surname\n3. Change score\n4. Exit");
        String choice = scanner.nextLine();
        switch (choice) {
            case "1" -> student.setName(scanner.next());
            case "2" -> student.setSurname(scanner.next());
            case "3" -> student.setScore(Integer.parseInt(scanner.next()));
            case "4" -> {
                System.out.println("Exiting...");
                System.exit(0);
            }
            default -> throw new IllegalArgumentException("Invalid choice");
        }
    }

    public void getAvgScoreOfAllStudent() {
        checkIfStudentIsEmpty();
        int avgScore = 0;
        for(int i = 0; i < repo.students.size(); i++) {
            avgScore += repo.students.get(i).getScore();
        }
        avgScore = avgScore / repo.students.size();
        System.out.println("Avg score of all students: " + avgScore);
    }

    public void getMaxScoreDueStudents() {
        checkIfStudentIsEmpty();
        int maxScore = repo.students.get(0).getScore();
        int idStudent = repo.students.get(0).getID();
        for(Student student : repo.students) {
            if(student.getScore() > maxScore) {
                maxScore = student.getScore();
                idStudent = student.getID();
            }
        }
        System.out.println("Student ID with max score: " + idStudent + " is " + maxScore);
    }

    public void getMinScoreDueStudents() {
        checkIfStudentIsEmpty();
        int minScore = repo.students.getFirst().getScore();
        int idStudent = repo.students.getFirst().getID();
        for(Student student : repo.students) {
            if(student.getScore() < minScore) {
                minScore = student.getScore();
                idStudent = student.getID();
            }
        }
        System.out.println("Student ID with min score: " + idStudent + " is " + minScore);
    }
}
