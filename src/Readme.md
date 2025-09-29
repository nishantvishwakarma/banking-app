# Spring Boot Banking POC

A Proof of Concept (POC) for a basic banking system built using **Spring Boot**, **Spring Security**, **Spring Data JPA**, and **MySQL**.

This project showcases core backend concepts including:
- RESTful API design
- Secure role-based access control
- Transaction management
- Basic account operations (deposit, withdrawal, balance check, fund transfer)

---

## Technologies Used

| Tech           | Version     |
|----------------|-------------|
| Java           | 17          |
| Spring Boot    | 3.1+        |
| Spring Security| ✅ Enabled  |
| MySQL          | 8.0.43      |
| Maven          | For builds  |
| Lombok         | For reducing boilerplate |

---

## 🧾 Features

- **Account Management**
  - Deposit, Withdraw, Transfer funds
  - View account balance
- **Role-Based Access**
  - `CUSTOMER`: Can view their own account balance
  - `MANAGER`: Can view all account balances
-  **In-Memory Authentication**
  - User roles and credentials are hardcoded for demonstration purposes

---

## Sample Users

```bash
Username: cust1
Password: pass123
Role: CUSTOMER

Username: manager
Password: admin123
Role: MANAGER

How to Run

Start MySQL and create the database

CREATE DATABASE banking_db;

Configure application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/banking_db
spring.datasource.username=YOUR_DB_USER
spring.datasource.password=YOUR_DB_PASS
spring.jpa.hibernate.ddl-auto=update

Build and run

mvn clean install
mvn spring-boot:run

API is now running at:

http://localhost:8080

CURL Commands To Test The APIs

Deposit Funds

curl -X POST "http://localhost:8080/api/accounts/{accountId}/deposit?amount=500" -u cust1:password

Withdraw Funds

curl -X POST "http://localhost:8080/api/accounts/{accountId}/withdraw?amount=200" -u cust1:password

Check Account Balance (Customer)

curl http://localhost:8080/api/accounts/{accountId}/balance -u cust1:password

Check Account Balance (Manager can access any)

curl http://localhost:8080/api/accounts/{accountId}/balance -u manager:password

Transfer Funds

curl -X POST http://localhost:8080/api/accounts/transfer \
  -u cust1:password \
  -H "Content-Type: application/json" \
  -d '{"fromAccountId":{accountId1},"toAccountId":{accountId2},"amount":100}'
