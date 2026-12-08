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
├── build.xml
├── Build BankManagement.bat
├── Run BankManagement.bat
├── README.md
└── *.dat
```

This project was developed for educational purposes and demonstrates the practical use of Java and object-oriented programming. It is not intended for production banking. 

##Starting Page:
<img width="1130" height="748" alt="image" src="https://github.com/user-attachments/assets/d9cea1c2-401b-4841-9715-5fd1bf4039d1" />

##User Panel:
<img width="1131" height="748" alt="image" src="https://github.com/user-attachments/assets/b2de5e3b-745c-431e-a0a4-4cf0a5faa4d8" />

##User Dashboard:
<img width="1132" height="750" alt="image" src="https://github.com/user-attachments/assets/c6e41a7d-521d-4d69-8c15-9b8bba57ce2c" />

##Profile and Security Page:
<img width="1127" height="745" alt="image" src="https://github.com/user-attachments/assets/ab4af810-89d5-438e-b54d-80fc8bbb78b8" />

##Profile
<img width="1133" height="749" alt="image" src="https://github.com/user-attachments/assets/e360924d-4918-47e8-bd93-8c4696aeae42" />

##Security Option
<img width="1133" height="750" alt="image" src="https://github.com/user-attachments/assets/f263df70-21ec-4da1-a65e-8cd96e6cf99e" />

##Transactions Option:
<img width="1127" height="741" alt="image" src="https://github.com/user-attachments/assets/f0f11421-8838-4acf-9c63-6b761b7984ee" />

##Summary List:
<img width="1132" height="750" alt="image" src="https://github.com/user-attachments/assets/6cc648f7-e94b-44cc-b6d5-0502c7b5cf75" />

##Interest Page:
<img width="1132" height="742" alt="image" src="https://github.com/user-attachments/assets/72aff2b9-de7d-43d3-9fa7-3fa03667165d" />

##Billing Page:
<img width="1132" height="746" alt="image" src="https://github.com/user-attachments/assets/6e08d7b2-e170-4c92-ae58-41c270071f96" />

##Billing Option:
<img width="1138" height="740" alt="image" src="https://github.com/user-attachments/assets/0fed69d5-7e7c-4ca2-8112-1c52b832dee1" />

##Loan Management Page:
<img width="1132" height="737" alt="image" src="https://github.com/user-attachments/assets/36046ead-d6c8-4b25-9477-8518ea88d946" />

##Fixed Deposit Management Page:
<img width="1132" height="755" alt="image" src="https://github.com/user-attachments/assets/97fb343e-ce28-4305-a6db-1f21668c6138" />

##Admin Dashboard:
<img width="1125" height="749" alt="image" src="https://github.com/user-attachments/assets/f93ceff7-d52b-4c4b-8aac-986f7bd3ee7d" />





## Author

**Jaima Islam Sadia**  
Student ID: **2322124**  
Programming Language II (Java OOP)  
Summer 24
