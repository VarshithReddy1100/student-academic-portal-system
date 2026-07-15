# 🎓 Student Academic Portal System

A desktop-based academic management system developed using **Java, JDBC, and MySQL** to simplify student record management and academic tracking.

The portal provides a centralized platform for managing student information, academic performance, attendance, and course details while ensuring secure access through authentication mechanisms.

---

## 🚀 Features

### 👨‍🎓 Student Management

* Add new student records
* Update existing student information
* Delete student records
* Search students by ID or name

### 📚 Academic Management

* Manage subjects and courses
* Store semester-wise academic records
* Track grades and performance
* Generate academic summaries

### 📅 Attendance Tracking

* Record attendance details
* Monitor attendance percentages
* View attendance reports

### 🔐 Secure Authentication

* User login system
* Password protection using **SHA-256 hashing**
* Secure database storage of credentials

### 📊 Dashboard

* Academic overview dashboard
* Quick access to student details
* Performance insights and statistics

---

## 🛠️ Technologies Used

| Technology | Purpose                  |
| ---------- | ------------------------ |
| Java       | Application Development  |
| JDBC       | Database Connectivity    |
| MySQL      | Database Management      |
| Swing/AWT  | Graphical User Interface |
| SHA-256    | Password Security        |

---

## 🏗️ System Architecture

```text
User Interface (Java Swing)
          ↓
Business Logic Layer
          ↓
JDBC Connectivity
          ↓
MySQL Database
```

---

## 📂 Project Structure

```text
student-academic-portal/
│
├── src/
│   ├── model/
│   ├── controller/
│   ├── view/
│   └── database/
│
├── resources/
├── screenshots/
├── README.md
└── student_portal.sql
```

---

## ⚙️ Installation and Setup

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/yourusername/student-academic-portal.git
```

### 2️⃣ Configure MySQL Database

Create a database:

```sql
CREATE DATABASE student_portal;
```

Import the SQL file:

```sql
SOURCE student_portal.sql;
```

### 3️⃣ Update Database Credentials

Modify your database configuration file:

```java
String url = "jdbc:mysql://localhost:3306/student_portal";
String username = "root";
String password = "your_password";
```

### 4️⃣ Run the Application

Compile and execute the project:

```bash
javac Main.java
java Main
```

---

## 📸 Screenshots

Add screenshots of:

* Login Page
* Dashboard
* Student Management Module
* Attendance Module
* Result Management Module

---

## 🔒 Security Features

* SHA-256 password hashing
* Secure login authentication
* Protected database access
* Input validation to prevent invalid data entries

---

## 📈 Future Enhancements

* Faculty module
* Online result publishing
* Email notifications
* Student profile pictures
* PDF report generation
* Web-based version using Spring Boot

---

## 🎯 Learning Outcomes

This project helped in understanding:

* Java Object-Oriented Programming
* JDBC connectivity
* CRUD operations
* Database design and normalization
* Authentication and security
* Desktop application development

---

## 👨‍💻 Author

**Varshith Reddy Surakanti**

B.Tech Computer Science and Engineering (Data Science and Machine Learning)

Lovely Professional University

---

⭐ If you found this project useful, consider giving it a star on GitHub!
