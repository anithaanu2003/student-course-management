# Student Course Management System

A Spring Boot based RESTful web application to manage students and their course enrollments.  
This project demonstrates the use of Java data structures, Spring Boot, REST APIs, and database connectivity.

---

## 📌 Project Overview

The Student Course Management System allows users to:
- Add new students
- View all students
- View a student by ID
- Delete a student

The application is built using Spring Boot and follows a clean layered architecture (Controller → Service → Repository).

---

## 🛠️ Tech Stack

- **Java**
- **Spring Boot**
- **Spring Web**
- **Spring Data JPA**
- **H2 In-Memory Database**
- **Maven**
- **IntelliJ IDEA**

---

## 🧩 Java Data Structures Used

This project uses multiple Java data structures to manage data efficiently:
- **List** – to store and retrieve all students
- **Set** – to prevent duplicate student emails
- **Map** – for quick lookup of students by email
- **Queue** – to process student operations in order
- **Strings** – for handling student details like name, email, and course

---

## 🔗 REST API Endpoints

### ➕ Create Student
POST /api/students
**Request Body:**
```json
{
  "name": "Anitha",
  "email": "anitha@gmail.com",
  "course": "Spring Boot"
}


Get All Students
GET /api/students

Get Student By ID
GET /api/students/{id}

Delete Student
DELETE /api/students/{id}

Database

Uses H2 in-memory database

Automatically configured with Spring Data JPA

Data persists while the application is running.

How to Run the Project
1. Clone Repository
git clone https://github.com/anithaanu2003/student-course-management.git

2. Open the project in IntelliJ IDEA

3. Run:
StudentCourseManagementApplication.java

4. Application will start on:
http://localhost:8080


Learning Outcomes

Understanding of Java collections and data structures

Hands-on experience with Spring Boot

Building RESTful web services

Implementing CRUD operations

Connecting Spring Boot applications to a database.

Author

Anumolu Anitha
