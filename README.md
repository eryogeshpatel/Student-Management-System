# Student Management System

A console-based Student Management System developed using Java. The application allows users to manage student records through a simple menu-driven interface.

## Features

- Add Student
- View All Students
- Search Student by Roll Number
- Update Student Name
- Update Student Marks
- Update Both Name and Marks
- Delete Student Record
- Calculate Average Marks
- Find Topper
- Exit the Application

## Technologies Used

- Java
- Java Scanner
- Arrays
- Object-Oriented Programming
- VS Code

## Concepts Used

- Classes and Objects
- Encapsulation
- Constructors
- Private Data Members
- Getter and Setter Methods
- Arrays of Objects
- Static Variables and Methods
- Methods
- Loops
- Conditional Statements
- Switch-Case
- User Input using Scanner

## Project Structure

```text
Student-Management-System/
│
├── Student.java
├── StudentManagementSystem.java
└── README.md

Class Description
Student.java

The Student class represents a student record and contains:

Roll Number
Student Name
Marks

The class uses private data members with getter and setter methods to implement encapsulation.

StudentManagementSystem.java

This class contains the main application logic and provides a menu-driven interface for managing student records.

How the Application Works

When the application starts, the user enters the number of students to be managed.

The application then displays the following menu:

1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Calculate Average Marks
7. Find Topper
8. Exit

The user can select an operation from the menu and manage student records accordingly.

How to Run
Prerequisites

Install Java JDK on your system.

Compile

Open the project directory in the terminal and run:

javac Student.java StudentManagementSystem.java
Run
java StudentManagementSystem
Example
Enter No of student in the class:
3

1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Calculate Average Marks
7. Find Topper
8. Exit
Key Learning Outcomes

Through this project, I practiced:

Java programming fundamentals
Object-oriented programming concepts
Encapsulation
Working with arrays of objects
Creating and using methods
Taking user input
Implementing CRUD-like operations
Searching and updating records
Calculating average marks
Finding the highest marks among students
Future Improvements

Possible future enhancements include:

Using ArrayList instead of a fixed-size array
Adding input validation
Adding exception handling
Storing student data permanently using files or a database
Adding a graphical user interface
Adding sorting functionality
Author

Yogesh Patel

GitHub: https://github.com/eryogeshpatel
