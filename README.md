# Bank-Transacation-Management-System-

A robust backend REST API application built with **Spring Boot** and **Spring Data JPA** to manage essential banking operations. This system handles account creation, real-time balance tracking, and secure fund transactions.

## 🚀 Key Features

* **Account Creation**: Automatically generates a unique 10-digit account number upon registration.
* **Default Balance**: New accounts are initialized with a starting balance of ₹10,000.
* **Transaction Management**: Supports Deposit, Withdrawal, and Inter-account Fund Transfers.
* **Transaction History**: Maintains a complete log of all activities (Deposit/Withdrawal) with timestamps.
* **Security Checks**: Includes logic for "Insufficient Balance" and "Account Not Found" error handling.

## 🛠️ Tech Stack

* **Language:** Java 17+
* **Framework:** Spring Boot (Web, Data JPA)
* **Database:** MySQL / PostgreSQL (Configurable via JPA)
* **ORM:** Hibernate
* **Build Tool:** Maven

## 📋 API Documentation

### 🏦 Bank Controller (`/Bank`)
| Method | Endpoint | Description | Key Requirement |
| :--- | :--- | :--- | :--- |
| `POST` | `/Bank/open` | Create a new bank account. | RequestBody: `name` |
| `GET` | `/Bank/balance` | Fetch account details & balance. | Header: `accno` |

### 💸 Transaction Controller (`/transaction`)
| Method | Endpoint | Description | Key Requirement |
| :--- | :--- | :--- | :--- |
| `POST` | `/transaction/Withdraw` | Withdraw money from account. | Headers: `acno`, `amount` |
| `POST` | `/transaction/Deposite` | Deposit money into account. | Headers: `acno`, `amount` |
| `PUT` | `/transaction/Transfer` | Transfer funds between accounts. | Headers: `facno`, `sacno`, `amount` |
| `GET` | `/transaction/statment` | View transaction history. | Header: `acno` |

## 📂 Database Schema

The project uses two primary entities:
1.  **Account**: Stores account number, holder name, and current balance.
2.  **Transaction**: Stores transaction ID, account number, type (DEPOSIT/WITHDRAW), amount, and date.

## ⚙️ How to Run

1.  **Clone the project:**
    ```bash
    git clone [https://github.com/your-username/bank-management-system.git](https://github.com/your-username/bank-management-system.git)
    ```
2.  **Configure Database:** Update `src/main/resources/application.properties` with your database credentials.
3.  **Build & Run:**
    ```bash
    mvn clean install
    ```
    ```bash
    mvn spring-boot:run
    ```

---
Developed by **[Ronak Aslaliya]**
