# Assignment 1 — Object-Oriented Student Management System

**Student:** Baktiyarova Aruzhan  
**Group:** SE-2533

## 1. Project Overview

This project is a simple Student Management System developed in Java using object-oriented programming principles.

The program stores student information, manages academic credits and GPA, and calculates course statistics.

The project demonstrates Java fundamentals, including classes, objects, constructors, methods, encapsulation, arrays, loops, and conditional statements.

## 2. Class Descriptions

### Student.java

The Student class represents an individual student.

Private fields:

- `name` - student's full name.
- `id` - student identification number.
- `major` - academic program.
- `gpa` - current GPA.
- `credits` - total earned credits.

The constructor initializes the student's name, ID, and major. The initial GPA and credits are set to zero.

The class uses getters and setters to provide controlled access to private fields.

Main methods:

- `addCredits(int c)` - increases the number of credits.
- `updateGPA(double newGPA)` - updates the student's GPA.
- `isHonors()` - checks whether the GPA is at least 3.5.
- `toString()` - returns student information as a string.

### Course.java

The Course class represents an academic course.

It contains the course name, instructor name, and an array of Student objects.

This demonstrates a has-a relationship between the Course and Student classes, described as composition in the assignment.

Main methods:

- `addStudent(Student s, int index)` - adds a student to the array.
- `courseAverageGPA()` - calculates the average GPA.
- `highestCreditStudent()` - finds the student with the highest number of credits.
- `toString()` - returns course information.

### Main.java

The Main class is the entry point of the application.

It creates five students, updates their GPA and credits, adds them to a course, and displays the results.

Additional static methods:

- `getTopStudent()` - finds the student with the highest GPA.
- `countHonors()` - counts honors students.
- `totalCredits()` - calculates the total number of credits.

## 3. How to Compile and Run

Requirements: Java JDK 17 or later.

Open a terminal in the project directory.

Compile:

```bash
javac -d out src/*.java
```

Run:

```bash
java -cp out Main
```

## 4. Program Output

The program displays student information, course details, average GPA, the top student, the number of honors students, and total credits.

![Program Output](docs/screenshots/output.png)

## 5. Reflection

During this assignment, I practiced Java fundamentals and object-oriented programming principles. I learned how to organize a program using separate classes, constructors, methods, and arrays of objects.

One challenge was ensuring that method names and constructor parameters were consistent between classes. Encapsulation helped protect student data through private fields and validated setters. This assignment also helped me practice Git and GitHub by organizing my work into meaningful commits.