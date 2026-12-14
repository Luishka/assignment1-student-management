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
    public void addStudent(Student s, int index){
        if (s == null) {
            System.out.println("Cannot add null student");
            return;
        }
        if (index < 0 || index >= students.length){
            System.out.println("Invalid index");
            return;
            }
        if (students[index] != null){
            System.out.println("This position is already occupied");
            return;
        }
        students[index] = s;

    }
    public double courseAverageGPA(){
        double sum = 0.0;
        int count = 0;
        for (Student s: students){
            if (s!= null){
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0: sum/count ;
    }

    public Student highestCreditStudent(){
        Student top = null;
        for (Student s: students){
            if (s!= null){
                if (top == null || s.getCredits() > top.getCredits()){
                    top = s;
                }
            }
        }
        return top;
    }

    @Override
    public String toString(){
        int enrolled = 0;
        for (Student s: students){
            if (s!= null){
                enrolled++;
            }
        }
        return "Course{courseName='" + courseName + "' , instructor='" + instructor +
                "', enrolled=" + enrolled + "/" + students.length +
                ", averageGPA=" + courseAverageGPA() + "}";

    }
}
