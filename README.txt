STUDENT RESULT MANAGEMENT SYSTEM
MCA Semester I - OOP Using Java

REQUIREMENTS
- Java JDK 8 or later
- Any Java IDE, or a terminal/command prompt

FILES
Person.java             Parent class for common person details
Student.java            Student class; extends Person
Subject.java            Stores subject details
Marks.java              Stores a subject and marks (validates 0-100)
ResultOperations.java   Interface for result calculations
Result.java             Calculates total, percentage, grade and pass/fail
ResultManager.java      Stores students in an array; search, sort, topper,
                        rank, failed-student list and subject averages
Main.java               Menu-driven application

HOW TO RUN USING TERMINAL
1. Extract this ZIP file.
2. Open a terminal/command prompt in the extracted folder.
3. Compile:
       javac *.java
4. Run:
       java Main

PROJECT RULES
- Maximum students: 100
- Subjects: Java, DBMS, Computer Organization, Computer Networks
- Maximum marks per subject: 100
- Passing marks per subject: 40
- Grade scale:
    90-100: A+
    80-89:  A
    70-79:  B
    60-69:  C
    40-59:  D
    Below 40 in any subject: F / FAIL

OOP CONCEPTS
- Encapsulation: private fields and public getters
- Inheritance: Student extends Person
- Interface / abstraction: Result implements ResultOperations
- Polymorphism: interface implementation and method overriding
- Arrays: Student[], Marks[] and Subject[]

NOTES
- Data is stored in memory using arrays. It is not saved after the program exits.
- Name search is an exact case-insensitive match.
- Equal totals receive the same rank.
- The project is designed as a beginner-friendly console application.
