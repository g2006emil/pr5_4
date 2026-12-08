package ru;

import java.util.Arrays;

public class Main {

    static class Student implements Comparable<Student> {

        int id;
        String name;

        Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public int compareTo(Student other) {
            return Integer.compare(this.id, other.id);
        }
    }

    public static void main(String[] args) {

        Student[] students = {
                new Student(103, "Иван"),
                new Student(101, "Анна"),
                new Student(102, "Олег")
        };

        Arrays.sort(students);

        for (Student student : students) {
            System.out.println(
                    student.id + " - " + student.name
            );
        }
    }
}
