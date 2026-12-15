# Assignment 1: Object-Oriented Student Management System

## A. Project Overview

This project is a Java console application built to manage student profiles and course enrollments using Object-Oriented Programming principles. It consists of three classes:

- `Student` represents an individual student and stores their personal and academic data (`name`, `id`, `major`, `gpa`, `credits`).
- `Course` manages an array of `Student` objects and calculates course statistics, including the average GPA and the student with the highest number of earned credits.
- `Main` serves as the driver program that instantiates `Student` objects, updates their GPAs and credits, enrolls students into a `Course`, and processes an array of students.

The program applies core Java concepts covered in class: variables and data types, conditional statements (`if`), loops (`for` and enhanced `for`), arrays of objects, constructors, methods, encapsulation (`private` fields accessed via getters and setters), and composition (a `Course` contains `Student` objects).

## B. Class Descriptions

### Student
- **Fields (all private):** `name`, `id`, `major`, `gpa`, `credits`.
- **Constructor:** `Student(String name, String id, String major)` initializes the student's name, ID, and major, and sets default values `gpa = 0.0` and `credits = 0`.
- **Methods:**
  - getters and setters for all fields (with validation checks to prevent invalid GPA or negative credit values);
  - `addCredits(int c)` increases the student's total earned credits;
  - `updateGPA(double newGPA)` updates the student's current GPA;
  - `isHonors()` returns `true` if `gpa >= 3.5`, and `false` otherwise;
  - `toString()` returns a formatted text summary of the student's information.

### Course
- **Fields (all private):** `courseName`, `instructor`, `students[]` (an array of `Student` objects).
- **Constructor:** `Course(String courseName, String instructor, int size)` sets the course name and instructor and creates an empty `Student` array of length `size`.
- **Methods:**
  - `addStudent(Student s, int index)` adds a student at the specified `index` after checking that the student is not `null`, the index is within valid bounds, and the slot is not already occupied;
  - `courseAverageGPA()` computes and returns the average GPA of enrolled students (returns `0.0` if the course has no students);
  - `highestCreditStudent()` finds and returns the `Student` with the maximum number of earned credits;
  - `toString()` returns a concise summary of the course, including enrollment count and average GPA.
- **Composition:** a `Course` *has* `Student` objects inside it. Students are stored inside the `students` array field of `Course`, demonstrating a "has-a" relationship.

### Main
Contains the `main` method to test both classes and three static helper methods that process an array of `Student` objects:
- `getTopStudent(Student[] arr)` returns the student with the highest GPA;
- `countHonors(Student[] arr)` counts and returns the number of honors students (`GPA >= 3.5`);
- `totalCredits(Student[] arr)` calculates and returns the total credits earned across all students in the array.

## C. Instructions to Compile and Run

```bash
cd src/main/java
javac org/example/*.java
java org.example.Main
```

*(If your `.java` files are directly inside `src/` without `package org.example;`, run `cd src`, then `javac *.java`, and `java Main`.)*

## D. Screenshots

![Program Output](docs/Screenshots/Output.png)

## E. Reflection

In this assignment, I practiced building classes and objects in Java and connecting them together. I learned how to write constructors, getters, and setters, work with arrays of objects using loops, and organize my project in GitHub with a clear `README.md` file.

The hardest part for me was working with the `Student[]` array inside the `Course` class—especially checking that the index is valid, avoiding `NullPointerException` when some spots in the array are still empty, and making sure I do not overwrite an existing student. Using encapsulation made a lot of sense here because keeping the fields `private` forces other classes to go through methods that check the data first, which keeps everything cleaner and easier to fix if something goes wrong.