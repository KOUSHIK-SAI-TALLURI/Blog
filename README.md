
# 📝 Blog Platform (Spring Boot)

A secure, multi-user blog platform built using Spring Boot, Spring Security, and MySQL.  
The application supports authentication, role-based authorization, CRUD operations, likes, comments, and Dockerized deployment.

---

## 🚀 Features

- User Registration & Login (BCrypt password hashing)
- Role-based Authorization
- Create, Read, Update, Delete (CRUD) Blog Posts
- Public Feed for viewing posts
- Like & Comment system
- Profile Management
- RESTful API Design
- Dockerized Deployment using Docker Compose
- MySQL Database Integration

---

## 🏗️ Tech Stack

**Backend**
- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- Hibernate

**Database**
- MySQL

**Security**
- BCrypt password encoding
- Role-based access control

**DevOps**
- Docker
- Docker Compose

**Build Tool**
- Maven

---

## 🗂️ Project Architecture

```

Client → REST Controllers → Service Layer → Repository Layer → MySQL

````

- Controllers handle HTTP requests
- Services contain business logic
- Repositories interact with database
- Spring Security manages authentication & authorization

---

## 🔐 Security Implementation

- Passwords are hashed using BCrypt
- Only authenticated users can create posts
- Users can modify/delete only their own posts
- Role-based access control enforced at service/controller level

---

## 🐳 Docker Setup

The application is containerized using Docker.

### Run using Docker Compose:

```bash
docker-compose up --build
````

This will:

* Start Spring Boot application
* Start MySQL container
* Connect both via internal Docker network

---

## 🛠️ Running Locally (Without Docker)

1. Clone the repository:

```bash
git clone https://github.com/KOUSHIK-SAI-TALLURI/Blog.git
```

2. Configure MySQL in `application.properties`

3. Run:

```bash
mvn spring-boot:run
```

---

## 📌 Database Schema Overview

* **User**

  * id
  * username
  * password
  * role

* **Post**

  * id
  * title
  * content
  * createdAt
  * user (Many-to-One)

* **Comment**

  * id
  * content
  * post (Many-to-One)
  * user (Many-to-One)

* **Like**

  * id
  * post (Many-to-One)
  * user (Many-to-One)

---

## 📈 Future Enhancements(Maybe)

* Pagination for public feed
* JWT-based authentication
* Caching (Redis)
* CI/CD pipeline
* Deployment to cloud platform

---

## 👨‍💻 Author

**Talluri Koushik Sai**
Backend Developer | Java | Spring Boot | Cloud Enthusiast

GitHub: [https://github.com/KOUSHIK-SAI-TALLURI](https://github.com/KOUSHIK-SAI-TALLURI)
LinkedIn: [https://www.linkedin.com/in/koushik-sai-60a724305/](https://www.linkedin.com/in/koushik-sai-60a724305/)

```
