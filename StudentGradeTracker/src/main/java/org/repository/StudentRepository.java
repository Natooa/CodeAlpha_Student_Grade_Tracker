package org.repository;

import org.entity.Student;
import org.studentmanager.StudentManager;

import java.util.*;
import java.util.stream.Collectors;

public class StudentRepository {
    public static final List<Student> students = new ArrayList<>();
    private final StudentManager studentManager = new StudentManager(this);
    private final Scanner scanner = new Scanner(System.in);

    public StudentRepository() {

    }

    public List<Student> getStudentsList() {
        checkIfStudentIsEmpty();
        return students;
    }

    public void printAllStudents() {
        checkIfStudentIsEmpty();

        for(Student student : students) {
            System.out.println(student);
        }
        System.out.println("---------------- STATISTIC ----------------");
        studentManager.getAvgScoreOfAllStudent();
        studentManager.getMaxScoreDueStudents();
        studentManager.getMinScoreDueStudents();
    }

    public void printAllStudentByScore() {
        checkIfStudentIsEmpty();

        List<Student> copyOfStudents = new  ArrayList<>(students);

        Collections.sort(copyOfStudents, Comparator.comparing(Student::getScore).reversed());
        for(Student student : copyOfStudents) {
            System.out.println(student);
        }
    }

    public void addStudent() {
        System.out.println("Adding student: ");
        System.out.println("Name: ");
        String name = scanner.nextLine();
        System.out.println("Surname: ");
        String surname = scanner.nextLine();
        System.out.println("Score: ");
        int score = scanner.nextInt();
        scanner.nextLine();
        Student student = new Student(name, surname, score);
        students.add(student);
    }

    public void removeStudentByID(int ID) {
        Student student = getStudentByID(ID);
        students.remove(student);
    }

    public Student getStudentByID(int ID) {
        for(int i =  0; i < students.size(); i++) {
            if(students.get(i).getID() == ID) {
                return students.get(i);
            }
        }
        throw new IllegalArgumentException("Student with ID " + ID + " not found");
    }

    public static void checkIfStudentIsEmpty() {
        if(students.isEmpty()) {
            throw new IllegalArgumentException("Sorry list of students is empty");
        }
    }
}
