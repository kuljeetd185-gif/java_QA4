# Expense Tracker (QA4 Mini Project)

## Student Mini Project - JavaFX + JDBC + MySQL

---

## 📌 Project Title
Simple Expense Tracker System

---

## 📌 Technology Used

- Java 22
- JavaFX 25.0.2
- MySQL 8.0.33
- JDBC Connector
- VS Code

---

## 📌 Project Description

This project is a desktop-based Expense Tracker application
developed using JavaFX and MySQL.

Users can:

- Add expenses
- View expenses
- Delete expenses
- Manage records using database

The system follows CRUD operations using JDBC.

---

## 📌 Features

✔ Login Screen  
✔ Dashboard Screen  
✔ Add Expense Form  
✔ MySQL Database Connectivity  
✔ CRUD Operations  

---

## 📌 Folder Structure


ExpenseTracker/
│
├── src/app/
│ ├── MainApp.java
│ ├── DBConnection.java
│ ├── Expense.java
│ ├── ExpenseDAO.java
│ ├── LoginView.java
│ ├── DashboardView.java
│ └── ExpenseFormView.java
│
├── lib/
│ └── mysql-connector-j-8.0.33.jar
│
├── .vscode/
│ └── launch.json
│
├── database.sql
└── README.md


---

## 📌 Database Details

Database Name: `expense_tracker`

Tables:

1. users
2. categories
3. expenses

---

## 📌 How To Setup Database

1. Open MySQL
2. Run `database.sql`
3. Database and tables will be created

---

## 📌 How To Run Project

### Step 1: Compile

```bash
javac ^
--module-path "C:\Program Files\javafx-sdk-25.0.2\lib" ^
--add-modules javafx.controls ^
-cp "lib\mysql-connector-j-8.0.33.jar" ^
-d bin ^
src\app\*.java

java ^
--module-path "C:\Program Files\javafx-sdk-25.0.2\lib" ^
--add-modules javafx.controls ^
-cp "bin;lib\mysql-connector-j-8.0.33.jar" ^
app.MainApp