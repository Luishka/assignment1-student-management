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

        Course oopCourse = new Course("Object-Oriented Programming", "Dr.Akhmetov", 2);
        oopCourse.addStudent(s1);
        oopCourse.addStudent(s2);
        oopCourse.addStudent(s3);

        System.out.println("=== Course Info ===");
        System.out.println(oopCourse);

        System.out.println("\n=== Enrolled Students ===");
        for (Student s : oopCourse.getStudents()){
            if (s != null){
                System.out.println(s);
            }
        }
        System.out.println("\nTop student by credits: " + oopCourse.getTopStudent());
        System.out.printf("Average GPA: %.2f%n", oopCourse.averageGPA());
    }
}