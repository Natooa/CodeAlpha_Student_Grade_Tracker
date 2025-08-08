package org.entity;

import java.util.Comparator;
import java.util.Objects;

public class Student {
    //fields of class Student
    private final int ID;
    private String name;
    private String surname;
    private int score;

    //filed for count Students
    private static int countOfStudent = 0;

    //constructor of class Student
    public Student(String name, String surname, int score) {
        if((name == null || surname == null) || (name.trim().isEmpty() || surname.trim().isEmpty())) {
            throw new IllegalArgumentException("Incorrect input data of name or surname.\nPlease check and change data");
        }
        if(score < 0 || score > 100) {
            throw new IllegalArgumentException("Incorrect input data of score.\nPlease check and change data");
        }

        this.ID = ++countOfStudent;
        this.name = name;
        this.surname = surname;
        this.score = score;
    }

    //getters of class Student
    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getScore() {
        return score;
    }

    //setters of class Student

    public void setName(String name) {
        if(name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Incorrect input data of name.\nPlease check and change data");
        }
        this.name = name;
    }

    public void setSurname(String surname) {
        if(surname == null || surname.trim().isEmpty()) {
            throw new IllegalArgumentException("Incorrect input data of name.\nPlease check and change data");
        }
        this.surname = surname;
    }

    public void setScore(int score) {
        if(score < 0 || score > 100) {
            throw new IllegalArgumentException("Incorrect input data of score.\nPlease check and change data");
        }
        this.score = score;
    }

    //equals and hashcode for each student will be different
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return ID == student.ID;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(ID);
    }

    //how to show Student
    @Override
    public String toString() {
        return "Student{" +
                "ID=" + ID +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", score=" + score +
                '}';
    }
}

//class ScoreComparator implements Comparator<Student> {
//    @Override
//    public int compare(Student o1, Student o2) {
//        return o1.getScore() - o2.getScore();
//    }
//}
