# 🎓 Student Management System

A console-based Student Management System developed using **Java**, **Oracle SQL**, and **JDBC** to manage student records efficiently.  
The project performs complete CRUD operations and demonstrates core Java, database connectivity, and OOPs concepts.

---

# 🚀 Features

✅ Add Student  
✅ View Students  
✅ Search Student by ID  
✅ Update Student Marks  
✅ Delete Student Record  
✅ Automatic Grade Calculation  
✅ Oracle Database Connectivity using JDBC  
✅ Menu-Driven Console Application  
✅ Exception Handling  

---

# 🛠️ Technologies Used

- Java
- Oracle SQL
- JDBC
- VS Code
- Git & GitHub

---

# 📚 Concepts Implemented

- Object-Oriented Programming (OOPs)
- Classes & Objects
- Constructors
- Encapsulation
- Exception Handling
- JDBC Connectivity
- CRUD Operations
- SQL Queries
- PreparedStatement
- ResultSet

---

# 🗄️ Database Used

## Oracle SQL

### Table: students

| Column Name | Data Type |
|-------------|-----------|
| id | NUMBER |
| name | VARCHAR2(100) |
| age | NUMBER |
| course | VARCHAR2(100) |
| marks | NUMBER |

---

# ⚙️ JDBC Connectivity

The project connects Java application with Oracle SQL database using JDBC Driver (`ojdbc8.jar`).

---

# 📂 Project Structure

```text
StudentManagementSystem
│
├── src
│   ├── DBConnection.java
│   ├── Main.java
│   ├── Student.java
│   └── StudentDAO.java
│
├── lib
│
├── README.md
└── .gitignore


▶️ How to Run the Project
1️⃣ Compile Project
javac -cp ".;lib/ojdbc8.jar" src/*.java

2️⃣ Run Project
java -cp ".;lib/ojdbc8.jar;src" Main

💻 Sample Output
========== STUDENT MANAGEMENT SYSTEM ==========

1. Add Student
2. View Students
3. Search Student
4. Update Marks
5. Delete Student
6. Exit


🔥 Key Highlights
Real-time Oracle database integration
Professional CRUD implementation
Beginner-friendly architecture
Resume-ready Java project
Demonstrates backend development fundamentals

📈 Future Enhancements
Login Authentication
GUI using Java Swing
Attendance Management
Export Reports
Admin Dashboard
Student Performance Analytics

👩‍💻 Author
Shruti Dhote

Data Science Student | Java & SQL Enthusiast | Aspiring Software Developer

⭐ GitHub
If you like this project, give it a ⭐ on GitHub.
