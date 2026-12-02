
# Employee Management System

A Java-based desktop application designed to manage employee records efficiently using Java Swing and MySQL. The application provides a graphical user interface for adding, viewing, updating, and removing employee information.

## Project Overview

The Employee Management System simplifies employee data management through an interactive desktop interface. It allows an administrator to manage employee records and perform common operations using a MySQL database.

The project demonstrates Java GUI development, database connectivity, CRUD operations, and input validation.

## Features

- Login system
- Add new employee records
- View employee details
- Update employee information
- Remove employee records
- Input validation
- MySQL database connectivity using JDBC
- User-friendly desktop interface

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Graphical user interface |
| AWT | GUI components and event handling |
| JDBC | Database connectivity |
| MySQL | Database management |

## Project Structure

```text
Employee_Mangement_System/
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
├── lib/
│   └── MySQL Connector/J
└── README.md
```

## Application Flow

1. **Splash Screen — `Splash.java`**  
   Displays the application loading screen during startup.

2. **Login Page — `Login.java`**  
   Provides the login interface before the user accesses the system.

3. **Main Dashboard — `Main_Class.java`**  
   Acts as the main control panel and provides navigation to employee management operations.

4. **Add Employee — `AddEmployee.java`**  
   Allows the administrator to enter and save new employee details.

5. **View Employee — `ViewEmployee.java`**  
   Displays employee records stored in the database.

6. **Update Employee — `UpdateEmployee.java`**  
   Allows existing employee information to be modified.

7. **Remove Employee — `RemoveEmployee.java`**  
   Allows employee records to be deleted.

8. **Input Validation — `Validator.java`**  
   Contains methods for validating user input.

9. **Database Connectivity — `conn.java`**  
   Manages the JDBC connection between the Java application and MySQL.

## Requirements

Before running the project, make sure you have:

- Java Development Kit (JDK)
- MySQL Server
- MySQL Connector/J
- A Java IDE such as IntelliJ IDEA, Eclipse, or NetBeans

## Database Setup

1. Install and start MySQL Server.
2. Create the project database:

   ```sql
   CREATE DATABASE employeemanagement;
   ```

3. Create the required employee and login tables using the SQL schema for this project.
4. Configure the database connection in `conn.java`.

### Database Configuration

The application connects to MySQL using JDBC. Update the connection settings if your local MySQL configuration is different.

```java
String url = "jdbc:mysql://localhost:3306/employeemanagement?useSSL=false&serverTimezone=UTC";
String username = "root";
String password = "your_password";
```

Replace `your_password` with your local MySQL password. **Do not commit real database passwords or credentials to GitHub.**

## How to Run the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/ShivamPandit01-i/Employee_Mangement_System.git
   ```

2. Open the project in your preferred Java IDE.
3. Make sure MySQL Server is running.
4. Create and configure the `employeemanagement` database.
5. Add MySQL Connector/J to the project's libraries or classpath.
6. Run `Main_Class.java` to start the application.

## CRUD Operations

The application supports the following database operations:

| Operation | Description |
|---|---|
| Create | Add a new employee record |
| Read | View existing employee records |
| Update | Modify employee information |
| Delete | Remove an employee record |

## Learning Outcomes

This project provides practical experience with:

- Object-Oriented Programming (OOP)
- Java Swing and AWT
- GUI event handling
- CRUD operations
- JDBC database connectivity
- MySQL database management
- Input validation

## Future Improvements

- Employee attendance management
- Payroll management
- Employee search and filtering
- Role-based access control
- Dashboard analytics
- Export employee records to PDF or Excel
- Improved user interface

## Screenshots

Add screenshots of the application to this section:

- Login Page
- Main Dashboard
- Add Employee Page
- View Employee Page
- Update Employee Page

## Author

**Shivam Tiwari**

GitHub: [ShivamPandit01-i](https://github.com/ShivamPandit01-i)

## License

This project is created for educational and learning purposes.
