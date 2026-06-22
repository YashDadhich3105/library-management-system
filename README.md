# 📚 Library Management System (Java + MySQL)

## 📖 Project Overview

The Library Management System is a Java-based console application that helps manage library operations efficiently. The project is integrated with a MySQL database using JDBC and allows administrators to manage books, users, and book transactions.

## 🚀 Features

* Add new books to the library
* View all available books
* Add new users
* Issue books to users
* Return issued books
* Fine calculation for late returns
* MySQL database integration
* Menu-driven console interface
* JDBC connectivity

## 🛠️ Technologies Used

* Java
* JDBC (Java Database Connectivity)
* MySQL
* Eclipse IDE
* Object-Oriented Programming (OOP)

## 📂 Project Structure

```
LibraryManagementSystem/
│
├── src/
│   └── library/
│       ├── Main.java
│       ├── Library.java
│       └── DBConnection.java
│
├── database/
│   └── library_db.sql
│
└── README.md
```

## 🗄️ Database Setup

### Create Database

```sql
CREATE DATABASE library_db;
USE library_db;
```

### Create Books Table

```sql
CREATE TABLE books (
    id INT PRIMARY KEY,
    title VARCHAR(100),
    author VARCHAR(100),
    quantity INT
);
```

### Create Users Table

```sql
CREATE TABLE users (
    id INT PRIMARY KEY,
    name VARCHAR(100)
);
```

### Create Transactions Table

```sql
CREATE TABLE transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    book_id INT,
    user_id INT,
    issue_date DATE,
    return_date DATE,
    fine INT DEFAULT 0,
    FOREIGN KEY (book_id) REFERENCES books(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);
```

## ⚙️ Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/LibraryManagementSystem.git
```

### 2. Open in Eclipse

* Import the project into Eclipse.
* Ensure Java JDK is installed.
* Remove `module-info.java` if present.

### 3. Add MySQL Connector/J

* Download MySQL Connector/J.
* Add the `.jar` file to the project build path.

### 4. Configure Database Connection

Update the credentials in `DBConnection.java`:

```java
static final String URL = "jdbc:mysql://localhost:3306/library_db";
static final String USER = "root";
static final String PASSWORD = "12345678";
```

### 5. Run the Project

Run `Main.java` as a Java Application.

## ▶️ Sample Menu

```
1. Add Book
2. View Books
3. Add User
4. Issue Book
5. Return Book
6. Exit
```

## 🎯 Learning Outcomes

* Understanding JDBC connectivity
* Working with MySQL databases
* Applying OOP concepts in Java
* Implementing CRUD operations
* Building a real-world console application

## 🔮 Future Enhancements

* Graphical User Interface (Swing/JavaFX)
* Admin and User Authentication
* Search Books Feature
* Book Reservation System
* Report Generation
* Cloud Database Integration

## 👨‍💻 Author

**Yash Dadhich**

GitHub: https://github.com/YashDadhich3105

## 📄 License

This project is created for educational and learning purposes.
