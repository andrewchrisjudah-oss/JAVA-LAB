package main;

import model.Student;
import java.util.*;
import java.util.stream.*;

public class MainApp {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Alice", "CSE", 82));
        students.add(new Student(102, "Bob", "ECE", 65));
        students.add(new Student(103, "Charlie", "CSE", 74));
        students.add(new Student(104, "David", "MECH", 45));
        students.add(new Student(105, "Eva", "IT", 90));

        // a) Lambda – Sort descending
        students.sort(
            (s1, s2) -> Double.compare(s2.getPercentage(), s1.getPercentage())
        );

        System.out.println("Sorted Students:");
        students.forEach(s ->
            System.out.println(s.getName() + " : " + s.getPercentage())
        );

        // a) Lambda – Filter above 70%
        System.out.println("\nHigh Performers:");
        students.stream()
                .filter(s -> s.getPercentage() > 70)
                .forEach(s ->
                    System.out.println(s.getName())
                );

        // b) Streams – Average percentage
        double average = students.stream()
                                 .mapToDouble(Student::getPercentage)
                                 .average()
                                 .orElse(0);

        System.out.println("\nAverage Percentage: " + average);

        // b) Streams – Count passed students (>=50)
        long passedCount = students.stream()
                                   .filter(s -> s.getPercentage() >= 50)
                                   .count();

        System.out.println("Passed Students: " + passedCount);
    }
}
