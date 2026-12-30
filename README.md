# 🏦 Bank Management System

## 📌 Project Overview
The **Bank Management System** is a Java-based desktop application designed to simulate basic ATM banking operations. It provides a user-friendly graphical interface for managing customer accounts and performing banking transactions securely and efficiently.

The application allows users to register, log in using their credentials, deposit and withdraw money, check account balances, and view their recent transaction history. MySQL is used to store customer information and maintain transaction records.

## 🎯 Project Objectives
- Automate basic banking operations.
- Provide secure PIN-based user authentication.
- Maintain accurate customer and transaction records.
- Simplify deposit and withdrawal operations.
- Provide an organized transaction history through mini statements.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java Swing | Graphical User Interface (GUI) |
| Java AWT | GUI components and event handling |
| MySQL | Database management |
| JDBC | Database connectivity |
| Vs Code / IntelliJ IDEA | Development environment |

## ✨ Key Features

- **User Authentication:** Secure login using card number and PIN.
- **Customer Registration:** New users can register through the signup module.
- **Cash Deposit:** Deposit money into the account.
- **Cash Withdrawal:** Withdraw money with input and balance validation.
- **Balance Enquiry:** Check the available account balance.
- **Mini Statement:** View the latest five transaction records.
- **Transaction Management:** Store deposit and withdrawal records in the MySQL database.
- **User-Friendly Interface:** Interactive desktop GUI built with Java Swing.

## 📂 Project Structure

```text
Bank_Management_System/
│
├── src/
│   └── bank_management_system/
│       ├── Login.java
│       ├── Signup.java
│       ├── Signup2.java
│       ├── Signup3.java
│       ├── transaction.java
│       ├── Deposit.java
│       ├── Withdrawl.java
│       ├── BalanceEnquiry.java
│       └── MiniStatement.java
│
├── icons/
│   └── Application images and icons
│
└── README.md
```


## 🗄️ Database Management

MySQL is used to maintain customer details, login credentials, and banking transactions.

**Main Database Operations:**
- Store customer registration details.
- Validate login credentials.
- Record deposit and withdrawal transactions.
- Maintain account balance information.
- Retrieve recent transactions for mini statements.

## ⚙️ Installation & Setup

1. Clone this repository:

```bash
git clone https://github.com/chiragatri/bank_management_system.git
```

2. Open the project in Vs Code or IntelliJ IDEA.

3. Install and configure MySQL.

4. Create the required database and tables.

5. Configure your JDBC database connection with your MySQL credentials.

6. Add the MySQL JDBC Connector to the project.

7. Run `Login.java` to launch the application.

## 📸 Screenshots

Add your project screenshots here to demonstrate the application interface.

| Login Page | Registration Page |
|---|---|
| Add Login Screenshot | Add Signup Screenshot |

| Deposit & Withdrawal | Mini Statement |
|---|---|
| Add Transaction Screenshot | Add Statement Screenshot |

## 🚀 Future Enhancements

- Implement stronger authentication and password protection.
- Add transaction date and time tracking.
- Generate downloadable account statements.
- Improve database transaction handling.
- Add account management and profile update functionality.

## 👨‍💻 Developer

**Chirag Attri**

- GitHub: [@chiragatri](https://github.com/chiragatri)

---

⭐ If you find this project useful, consider giving it a star!
