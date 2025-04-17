


# Simple Blog Platform (Spring Boot)

This is a basic **Blog Platform** built using **Spring Boot** with user login and registration, blog creation/editing, and a Bootstrap-based front-end.

## Features

- User Registration & Login
- Create, Edit, and View Blog Posts
- Homepage to list all blogs
- Uses Bootstrap for front-end styling
- H2 or MySQL compatible (based on config)
- Spring Data JPA for database interaction

## Tech Stack

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Thymeleaf / Static HTML
- Maven

## Getting Started

### Prerequisites

- Java JDK 17+
- Maven
- (Optional) MySQL or use in-memory H2

### Running the Project

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/your-repo-name.git
   cd your-repo-name/blog
   ```

2. **Configure the Database**
   Update `src/main/resources/application.properties` to match your DB configuration or use H2 for testing.

3. **Run the Application**
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Access the App**
   Open your browser at: `http://localhost:8080`

### File Structure (Key Components)

- `BlogApplication.java` – Main Spring Boot app class
- `AuthController.java` – Handles login/registration
- `BlogController.java` – Handles blog operations
- `User.java` / `Blog.java` – JPA entities
- `index.html` / `home.html` – Static frontend pages

## How the application works

*link*

## License

This project is open-source and available under the [MIT License](LICENSE).

