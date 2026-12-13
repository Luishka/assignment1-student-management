package org.example;

public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size){
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }
    public String getCourseName(){
        return courseName;
    }
    public String getInstructor(){
        return instructor;
    }
    public Student[] getStudents(){
        return students;
    }
}
