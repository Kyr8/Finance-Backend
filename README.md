# Finance Data Processing & Access Control Backend

## Project Overview
This project is a robust backend system for a Finance Dashboard, developed as part of the **Zorvyn Backend Developer Intern** screening assessment. It manages financial records (income/expenses) and implements strictly enforced **Role-Based Access Control (RBAC)** to ensure data security across different user levels.

## Key Features
*   **Role-Based Security:** Custom access levels for Admin, Analyst, and Viewer roles.
*   **Financial Management:** Full CRUD support for transactions with category-based filtering.
*   **Live Dashboard Summary:** Real-time calculation of Total Income, Expenses, and Net Balance.
*   **Data Persistence:** Uses an H2 In-Memory Database for fast, zero-setup evaluation.
*   **Automatic Seeding:** Pre-populates the database with sample data on startup for immediate testing.

---

## Tech Stack
*   **Language:** Java 17+
*   **Framework:** Spring Boot 3.x / 4.x
*   **Security:** Spring Security (Basic Auth + Method Level Security)
*   **Database:** H2 (In-Memory)
*   **ORM:** Spring Data JPA (Hibernate)
*   **Build Tool:** Maven

---

## Getting Started

### Prerequisites
*   JDK 17 or higher
*   Maven 3.6+

### Running the Application
1. Clone the repository: `git clone <your-repo-link>`
2. Navigate to the directory: `cd finance-backend`
3. Run using Maven: `./mvnw spring-boot:run`
4. The server will start on: `http://localhost:8080`

---

## Role-Based Access Control (RBAC)
The system supports three distinct roles. Use the credentials below to test the access levels:


| Role    | Username  | Password    | Permissions                                      |
|---------|-----------|-------------|--------------------------------------------------|
| **Admin**   | admin     | admin123    | Full access (Create, Read, Update, Delete)      |
| **Analyst** | analyst   | analyst123  | View Dashboard Summary and Transaction Lists    |
| **Viewer**  | viewer    | viewer123   | View Dashboard Summary only (Forbidden from Lists) |

---

## API Endpoints

### 1. Finance Dashboard
*   **GET** `/api/finance/summary`
    *   *Access:* Admin, Analyst, Viewer
    *   *Returns:* JSON object with total income, total expense, and net balance.

### 2. Transaction Management
*   **GET** `/api/finance/transactions`
    *   *Access:* Admin, Analyst
*   **POST** `/api/finance/transactions`
    *   *Access:* Admin only
    *   *Body:* Transaction JSON (amount, category, type, date)

---

## Database Management
You can view the live database state while the app is running:
*   **URL:** `http://localhost:8080/h2-console`
*   **JDBC URL:** `jdbc:h2:mem:testdb`
*   **Username:** `sa`
*   **Password:** `password`

---

## Design Assumptions
1. **Access Control:** I implemented **Method Level Security** using `@PreAuthorize`. This ensures that even if a UI exists, the backend remains the ultimate gatekeeper.
2. **Dashboard Logic:** Calculations for the summary are performed in the Service layer using **Java Streams** for clean, efficient data processing.
3. **Validation:** Input validation is handled via `jakarta.validation` to prevent invalid financial entries (e.g., null amounts).
