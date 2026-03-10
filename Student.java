package model;

public class Student {
    private int studentId;
    private String name;
    private String department;
    private double percentage;

    public Student(int studentId, String name, String department, double percentage) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.percentage = percentage;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getPercentage() {
        return percentage;
    }
}
