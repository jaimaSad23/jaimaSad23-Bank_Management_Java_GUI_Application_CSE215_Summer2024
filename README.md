# NS Bank Management System

A Java-based desktop banking management application developed as an academic project for Programming Language II (Java OOP). The system provides a graphical interface for customers and administrators to manage bank accounts, transactions and other banking services.

## Student Information

| Field | Details |
| --- | --- |
| Name | Jaima Islam Sadia |
| Student ID | 2322124 |
| Course | CSE215: Programming Language II (Java OOP) |
| Semester | Summer 24 |
| Project Name | NS Bank Management System |

## Project Overview

The main objective of this project is to apply object-oriented programming concepts to a practical banking system. Customers can register, log in, manage their accounts and access banking services. Administrators can manage customer accounts, handle loan requests and monitor banking activities.

The application uses Java Swing for its navy-blue and white graphical user interface. Account information is stored locally using Java object serialization, allowing data to be retained between sessions without requiring a database server.

## Features

### Customer Banking

- Account registration and login
- Savings, Current and Student accounts
- Money deposits, withdrawals and transfers
- Account balance, transaction summary and transaction history
- Interest information and future balance calculation
- Loan requests, repayment and loan history
- Bill payments, including electricity, water, gas and internet bills
- Fixed deposits and investment tracking
- Profile management, password changes, PIN changes and security questions
- Notifications and feedback

### Administrator Panel

- View registered customers and account details
- View account assets
- Add or deduct account balances
- Suspend, resume or delete accounts
- Handle customer loan requests
- Send individual or system-wide notifications
- View customer feedback

## Object-Oriented Programming Concepts

| Concept | Implementation |
| --- | --- |
| Encapsulation | Private fields and getter/setter methods in classes such as `UserInformation` and `UserAccount`. |
| Inheritance | `UserAccount` extends `UserInformation`. `SavingAccount`, `CurrentAccount` and `StudentAccount` extend `UserAccount`. |
| Abstraction | The abstract `UserAccount` class defines common banking operations, including deposits, withdrawals and transfers. |
| Polymorphism | Account subclasses provide their own implementations of inherited banking methods. |
| Interfaces | The `Service` interface defines administrator operations implemented by `Admin`. |
| Singleton pattern | `Admin` uses a private constructor and a shared instance accessed through `getAdmin()`. |

### Account Class Hierarchy

```text
UserInformation
└── UserAccount (abstract)
    ├── SavingAccount
    ├── CurrentAccount
    └── StudentAccount

Service (interface)
└── Admin (implements Service)
```

## Technologies Used

- **Programming language:** Java
- **GUI:** Java Swing and AWT
- **IDE:** Apache NetBeans
- **Data storage:** Java serialization (`.dat` files)
- **Build tools:** Apache Ant / JDK command-line tools


## Project Structure

```text
BankManagement/
├── src/
│   ├── bankmanagement/
│   │   ├── BankManagement.java
│   │   ├── UserInterface.java
│   │   ├── GuiIO.java
│   │   ├── GuiInput.java
│   │   ├── Login.java
│   │   ├── Register.java
│   │   ├── UserInformation.java
│   │   ├── UserAccount.java
│   │   ├── SavingAccount.java
│   │   ├── CurrentAccount.java
│   │   ├── StudentAccount.java
│   │   ├── Admin.java
│   │   ├── Service.java
│   │   ├── LoanManagement.java
│   │   ├── PayBills.java
│   │   ├── InvestOption.java
│   │   └── Security.java
│   └── Icon/
├── dist/
│   └── BankManagement.jar
├── nbproject/
├── screenshots/
├── build.xml
├── Build BankManagement.bat
├── Run BankManagement.bat
├── README.md
└── *.dat
```

This project was developed for educational purposes and demonstrates the practical use of Java and object-oriented programming. It is not intended for production banking. The original application stores credentials in serialized files and contains hardcoded administrator credentials. Back up local data before updating the application, and do not publish real customer data, credentials or private `.dat` files in a public repository.

## Author

**Jaima Islam Sadia**  
Student ID: **2322124**  
Programming Language II (Java OOP)  
Summer 24
