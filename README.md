# 📌 User-Registration-System (Java + JDBC + MySQL)

## 🚀 Project Overview
This is a simple **User-Registration-System** built using **Java, JDBC, and MySQL**.
It performs basic **CRUD operations** like Register, Search, Update, Delete, and View users.

---

## ✨ Features
* 👤 Register new user with validation
* 🔍 Search user by first name
* ✏️ Update user email
* ❌ Delete user
* 📋 View all users

---

## 🛠 Technologies Used
* Java (JDK 21)
* JDBC (Java Database Connectivity)
* MySQL Database
* VS Code

---

## 🗄 Database Setup
Run the following SQL commands in MySQL:

```sql
CREATE DATABASE registrationdb;

USE registrationdb;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    email VARCHAR(100),
    mobile VARCHAR(15),
    password VARCHAR(50)
);
```

---

## 🔗 Database Configuration
Update your Java code with:

```
jdbc:mysql://localhost:3306/registrationdb
username: root
password: root
```

---

## ▶ How to Run the Project
1. Install Java (JDK 21)
2. Install MySQL and start server
3. Add MySQL JDBC Connector (`mysql-connector-j.jar`)
4. Import project into IDE (VS Code)
5. Run `Test.java`

---

## 📌 Project Modules

### 1️⃣ Register User
* Takes input (fristname, lastname, email, mobile, password ,confirm password)
* Validates all fields
* Stores data into MySQL

### 2️⃣ Search User
* Searches user by first name
* Displays user details

### 3️⃣ Update User
* Updates email using first name

### 4️⃣ Delete User
* Deletes user from database

### 5️⃣ View Users
* Displays all users in table format

---

## 🔐 Validations Used
* Name → only alphabets
* Email → valid format check
* Mobile → 10 digits only
* Password → 8–12 characters with:

  * Uppercase letter
  * Lowercase letter
  * Number
