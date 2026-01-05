🎓 Student Management System – Java + MySQL Project
📌 Project Overview

A console-based Student Management System developed using Core Java and JDBC.
The application allows users to add, view, update, and delete student records stored in a MySQL database.

🛠️ Technologies Used

Java (Core Java / Java OOP)

JDBC (Database Connectivity)

MySQL (student_db)

Scanner (User Input)

VS Code

🧩 OOP Concepts Implemented

Encapsulation

Abstraction

Classes & Objects

Method Overloading

Data Hiding

⚙️ Features

Add a new student with ID, Name, Department, and Marks

View all students in tabular format

Update existing student details by ID

Delete a student by ID

Menu-driven console application




How to Run the Project
# Compile all Java files
javac -cp ".;lib/mysql-connector-j-9.5.0.jar" *.java

# Run the main program
java -cp ".;lib/mysql-connector-j-9.5.0.jar" Main




Database Setup


-- Create database
CREATE DATABASE student_db;

-- Use database
USE student_db;

-- Create students table
CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    department VARCHAR(50),
    marks INT
);