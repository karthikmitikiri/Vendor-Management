# Vendor Management System

A role-based Vendor Management System built using **Java, Spring Boot, Spring Security, Spring Data JPA, and MySQL**. The application provides separate functionalities for Admins, Vendors, and Customers, with secure authentication, authorization, and product management.

## 🚀 Project Overview

The Vendor Management System is designed to simplify vendor administration, product management, and customer interactions through a centralized platform.

The application implements role-based access control (RBAC), ensuring that each user can access only the functionalities permitted by their assigned role.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application development |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Database operations |
| Hibernate | ORM and entity management |
| MySQL | Relational database |
| Maven | Dependency management |
| Lombok | Boilerplate code reduction |
| Postman | API testing |

## 👥 User Roles & Functionalities

### 1. Admin Module
The Admin has overall control of the application.

- Create Admin accounts.
- Create Vendor accounts.
- View all registered vendors.
- Update vendor information.
- Deactivate vendor accounts.
- View registered customers.
- View all products, including inactive products.

### 2. Vendor Module
Vendors can manage their own products.

- Add new products.
- View their own product listings.
- Update product information.
- Delete products (soft deletion).
- Manage product details such as name, description, price, quantity, and image URL.

### 3. Customer Module
Customers can browse and explore available products.

- Register a customer account.
- Authenticate using login credentials.
- Browse active products.
- Search products by name.
- View individual product details.

## 🔐 Security Implementation

Spring Security is used to implement authentication and role-based authorization.

Key security features:

- HTTP Basic Authentication.
- Stateless session management.
- BCrypt password encryption.
- Custom `UserDetailsService` implementation.
- Custom `UserPrincipal` implementing `UserDetails`.
- Role-based endpoint restrictions.
- Account deactivation through the `enabled` property.

### Role-Based Access

| Role | Access |
|---|---|
| ADMIN | `/api/admin/**` |
| VENDOR | `/api/vendor/**` |
| CUSTOMER | `/api/customers/**` |
| PUBLIC | `/api/public/**` |

Protected endpoints require valid HTTP Basic credentials and the appropriate role.

**Note:** The application currently uses HTTP Basic Authentication and does not issue JWT tokens.

## 🗄️ Database Design

The application uses MySQL with Spring Data JPA for persistence.

### Main Entities

**Users**
- id
- userName
- password
- email
- role
- enabled

**Vendor**
- id
- user_id
- businessName
- phone
- address

**Customer**
- id
- user_id
- fullName
- phone
- address

**Product**
- id
- vendor_id
- name
- description
- price
- quantity
- imageUrl
- active

### Entity Relationships

- Users ↔ Vendor: One-to-One
- Users ↔ Customer: One-to-One
- Vendor → Product: One-to-Many
- Product → Vendor: Many-to-One

The `UserRole` enum defines ADMIN, VENDOR, and CUSTOMER. Admin accounts do not require a separate profile entity.

## 📡 API Endpoints

### Admin APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/admin/admins` | Create Admin |
| POST | `/api/admin/vendors` | Create Vendor |
| GET | `/api/admin/vendors` | View all Vendors |
| PUT | `/api/admin/vendors/{id}` | Update Vendor |
| PATCH | `/api/admin/vendors/{id}/deactivate` | Deactivate Vendor |
| GET | `/api/admin/customers` | View all Customers |
| GET | `/api/admin/products` | View all Products |

### Vendor APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/vendor/products` | Add Product |
| GET | `/api/vendor/products` | View own Products |
| PUT | `/api/vendor/products/{id}` | Update Product |
| DELETE | `/api/vendor/products/{id}` | Delete Product |

### Customer APIs

Customer registration, login, product browsing, searching, and product details are supported.

Refer to the corresponding controller mappings for the exact customer endpoint paths.

## ⚙️ Installation & Setup

### Prerequisites

Make sure you have installed:

- Java JDK
- Maven
- MySQL Server
- Eclipse / Spring Tool Suite / IntelliJ IDEA
- Postman

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/Vendor-Management.git
```

### 2. Open the Project

Import the cloned project into your preferred IDE as an existing Maven project.

### 3. Configure MySQL

Create a database:

```sql
CREATE DATABASE vendor_management;
```

### 4. Configure application.properties

Update your database configuration in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/vendor_management
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

Use your own database credentials. For production, use environment variables and a managed schema migration strategy instead of relying on automatic schema updates.

### 5. Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Or run the main Spring Boot application class directly from your IDE.

The application will start on:

```text
http://localhost:8080
```

## 🧪 API Testing

The REST APIs can be tested using Postman.

For protected endpoints:

1. Select the required HTTP method.
2. Enter the API endpoint.
3. Navigate to Authorization.
4. Select Basic Auth.
5. Enter the appropriate username and password.
6. Provide the JSON request body where required.
7. Send the request and inspect the response.

The initial Admin account must be provisioned securely before using Admin-only endpoints.

## 🔮 Future Enhancements

- JWT-based authentication and authorization.
- React.js frontend integration.
- Product image upload and cloud storage.
- Shopping cart and order management.
- Payment gateway integration.
- Product reviews and ratings.
- Pagination and sorting.
- Centralized exception handling.
- API documentation using Swagger/OpenAPI.

## 👨‍💻 Developer

**Karthik Mitikiri**

Java Backend Developer | Spring Boot | Spring Security | REST APIs | MySQL

GitHub: https://github.com/karthikmitikiri

---

⭐ If you find this project interesting, consider giving it a star!
