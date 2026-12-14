package org.example;

public class Main {
    public static void main(String[] args){
        Student s1 = new Student("Amina", "S001", "Big Data Analysis");
        s1.updateGPA(3.85);
        s1.addCredits(45);

        Student s2 = new Student("Daniyar", "S002", "Software Engineering");
        s2.updateGPA(3.20);
        s2.addCredits(60);

        Student s3 = new Student("Madina", "S003", "Cybersecurity");
        s3.updateGPA(3.92);
        s3.addCredits(30);

        Student s4 = new Student("Leila", "S004", "Data Science");
        s4.updateGPA(3.60);
        s4.addCredits(50);

        Student s5 = new Student("Timur", "S005", "Computer Science");
        s5.updateGPA(3.40);
        s5.addCredits(35);

        Course oopCourse = new Course("Object-Oriented Programming", "Dr.Akhmetov", 5);
        oopCourse.addStudent(s1, 0);
        oopCourse.addStudent(s2, 1);
        oopCourse.addStudent(s3, 2);
        oopCourse.addStudent(s4, 3);
        oopCourse.addStudent(s5, 4);

        System.out.println("=== Course Info ===");
        System.out.println(oopCourse);

        System.out.println("\n=== Enrolled Students ===");
        for (Student s : oopCourse.getStudents()){
            if (s != null){
                System.out.println(s);
            }
        }
        System.out.println("\nTop student by credits: " + oopCourse.highestCreditStudent());
        System.out.printf("Average GPA: %.2f%n", oopCourse.courseAverageGPA());
        System.out.println("\n=== Part 2 Results ===");

        Student top = getTopStudent(oopCourse.getStudents());
        System.out.println("Student with highest GPA: " + top);

        System.out.println("Number of honors students: " +
                countHonors(oopCourse.getStudents()));

        System.out.println("Total credits: " +
                totalCredits(oopCourse.getStudents()));
    }
    public static Student getTopStudent(Student[] arr) {
        Student top = null;

        for (Student s : arr) {
            if (s != null) {
                if (top == null || s.getGpa() > top.getGpa()) {
                    top = s;
                }
            }
        }

        return top;
    }
    public static int countHonors(Student[] arr) {
        int count = 0;

        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }

        return count;
    }
    public static int totalCredits(Student[] arr){
        int total = 0;

        for (Student s : arr){
            if (s!= null){
                total += s.getCredits();
            }
        }
        return total;
    }
}