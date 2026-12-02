# Employee Management System

A Java-based desktop application developed to manage employee records efficiently using Java Swing and MySQL database connectivity. This project provides a graphical user interface (GUI) for performing employee management operations such as adding, viewing, updating, and removing employee details.

---

## 📌 Project Overview

The Employee Management System is designed to simplify employee data handling inside an organization. The application allows the administrator to manage employee information through an interactive desktop interface.

This project is built using:

* Java
* Java Swing
* AWT
* JDBC
* MySQL

---

## ✨ Features

* Secure Login System
* Add New Employee
* View Employee Details
* Update Employee Information
* Remove Employee Records
* Input Validation
* Database Connectivity using JDBC
* User-Friendly GUI

---

## 📂 Project Structure & Application Flow

```text
Employee_Mangement_System/
│
├── src/
│   └── employee/
│       └── management/
│           └── system/
│               ├── Splash.java
│               ├── Login.java
│               ├── Main_Class.java
│               ├── AddEmployee.java
│               ├── ViewEmployee.java
│               ├── UpdateEmployee.java
│               ├── RemoveEmployee.java
│               ├── Validator.java
│               └── conn.java
│
└── README.md
```

### 🔄 Application Flow

1. **Splash Screen (`Splash.java`)**

   * Displays the loading screen when the application starts.
   * Improves user experience by showing application initialization.

2. **Login Page (`Login.java`)**

   * Authenticates the user before accessing the system.
   * Ensures secure access to employee records.

3. **Main Dashboard (`Main_Class.java`)**

   * Acts as the main control panel of the application.
   * Provides navigation to all employee management operations.

4. **Add Employee (`AddEmployee.java`)**

   * Allows the administrator to add new employee details.

5. **View Employee (`ViewEmployee.java`)**

   * Displays all employee records stored in the database.

6. **Update Employee (`UpdateEmployee.java`)**

   * Enables modification of existing employee information.

7. **Remove Employee (`RemoveEmployee.java`)**

   * Deletes employee records from the database.

8. **Validation (`Validator.java`)**

   * Validates user inputs to prevent invalid data entry.

9. **Database Connectivity (`conn.java`)**

   * Manages JDBC connection between Java application and MySQL database.

---

## 🧩 Description of Files

### `Main_Class.java`

Main entry point of the application that launches the Employee Management System GUI.

### `Login.java`

Handles user login authentication.

### `Splash.java`

Displays the splash/loading screen when the application starts.

### `AddEmployee.java`

Used to add new employee details into the database.

### `ViewEmployee.java`

Displays employee records stored in the database.

### `UpdateEmployee.java`

Allows updating existing employee information.

### `RemoveEmployee.java`

Used to delete employee records from the database.

### `Validator.java`

Contains input validation methods.

### `conn.java`

Handles database connection using JDBC.

---

## 🛠️ Technologies Used

| Technology  | Purpose                   |
| ----------- | ------------------------- |
| Java        | Core Programming Language |
| Swing & AWT | GUI Development           |
| JDBC        | Database Connectivity     |
| MySQL       | Database Management       |

---

## 🗄️ Database Setup

1. Install MySQL.
2. Create a database.
3. Create employee table.
4. Update database credentials inside `conn.java`.

Example:

```java
String url = "jdbc:mysql://localhost:3306/employee_management";
String username = "root";
String password = "your_password";
```

---

## ▶️ How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/ShivamPandit01-i/Employee_Mangement_System.git
```

2. Open the project in:

   * IntelliJ IDEA
   * Eclipse
   * NetBeans
   * VS Code

3. Add MySQL JDBC Connector.

4. Configure the database.

5. Run:

```text
Main_Class.java
```

---

## 🚀 Future Improvements

* Attendance Management
* Payroll System
* Search Employee Feature
* Role-Based Authentication
* Dashboard Analytics
* Export Data to PDF/Excel
* JavaFX UI Integration

---

## 🎯 Learning Outcomes

Through this project, the following concepts were implemented and practiced:

* Object-Oriented Programming (OOP)
* Java GUI Development
* CRUD Operations
* Database Connectivity
* Form Validation
* Event Handling

---

## 📸 Screenshots

Add screenshots of:

* Login Page
* Dashboard
* Add Employee Page
* View Employee Page
* Update Employee Page

---

## 👨‍💻 Author

**Shivam Tiwari**

GitHub: [https://github.com/ShivamPandit01-i](https://github.com/ShivamPandit01-i)

---

## 📄 License

This project is created for educational and learning purposes.
