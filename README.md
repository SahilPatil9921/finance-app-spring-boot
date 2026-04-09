# 💰 Financial Records Backend (Spring Boot + JWT)

A secure and scalable backend system for managing financial transactions with role-based access control and real-time dashboard analytics.

---

# 📌 Project Overview

This project is a backend system designed to manage financial records such as income and expenses. It provides secure authentication using JWT, role-based authorization, transaction management, and analytical dashboard APIs.

The system ensures that each user can access only their own data, maintaining strict data isolation and security.

---

# ✨ Features

## 🔐 Authentication & Security

* User Registration & Login
* JWT-based Authentication
* Password Encryption using BCrypt
* Stateless session management

---

## 🎯 Role-Based Access Control (RBAC)

| Role    | Permissions                   |
| ------- | ----------------------------- |
| ADMIN   | Full access (CRUD operations) |
| ANALYST | View transactions + dashboard |
| VIEWER  | View transactions only        |

---

## 💰 Transaction Management

* Create Transaction (ADMIN only)
* View Transactions (All roles)
* Update Transaction (ADMIN only)
* Delete Transaction (ADMIN only)

### 🔍 Filtering Support

* Filter by **category**
* Filter by **type (INCOME / EXPENSE)**

---

## 📊 Dashboard APIs (Analytics)

* Total Income
* Total Expense
* Net Balance
* Category-wise breakdown

---

## 🔒 Data Security

* Each user can access only their own transactions
* User is extracted from JWT (not from request)
* Sensitive fields are controlled by backend

---

# 🧱 Tech Stack

* **Backend:** Spring Boot
* **Security:** Spring Security + JWT
* **Database:** MySQL
* **ORM:** JPA (Hibernate)
* **API Testing:** Swagger (OpenAPI)
* **Build Tool:** Maven

---

# ⚙️ How to Run the Project

1. Clone the repository
2. Open in IDE (IntelliJ / STS)
3. Configure database in `application.properties`
4. Run the main class

👉 Server will start at:

```
http://localhost:8080
```

---

# 🔐 Authentication Flow

1. Register user → `/auth/register`
2. Login → `/auth/login`
3. Get JWT token
4. Use token in header:

```
Authorization: Bearer <your_token>
```

---

# 📘 API Documentation

Swagger UI is available at:

👉 http://localhost:8080/swagger-ui/index.html

You can:

* View all APIs
* Test endpoints
* Authorize using JWT

---

# 🧪 API Endpoints Overview

## 🔐 Auth APIs

* `POST /auth/register`
* `POST /auth/login`

---

## 💰 Transaction APIs

* `POST /transactions` (ADMIN)
* `GET /transactions` (All roles)
* `PUT /transactions/{id}` (ADMIN)
* `DELETE /transactions/{id}` (ADMIN)

### 🔍 Filters

* `GET /transactions?category=Food`
* `GET /transactions?type=INCOME`

---

## 📊 Dashboard APIs

* `GET /dashboard/summary` (ADMIN, ANALYST)
* `GET /dashboard/category` (ADMIN, ANALYST)

---

# 🧠 Key Design Decisions

* Used **DTOs** to separate API input from database entities
* Implemented **JWT filter** for request authentication
* Applied **method-level security** using `@PreAuthorize`
* Ensured **user-specific data isolation**
* Designed APIs following **REST principles**

---

# 📈 Future Improvements (Optional)

* Date range filtering
* Pagination for transactions
* Export reports (PDF/Excel)
* Frontend integration

---

# 👨‍💻 Author

**Sahil Patil**
Backend Developer (Spring Boot)

---

# ⭐ Final Note

This project demonstrates real-world backend development practices including secure authentication, role-based authorization, and data-driven analytics.

---
