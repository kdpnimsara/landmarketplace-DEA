# 🏡 Land Marketplace

A Spring Boot web application for managing land marketplace operations.

## Features

*   **Spring Boot Framework**: Built on robust Spring Boot infrastructure.
*   **Web MVC**: Utilizing Spring Web for MVC architecture.
*   **Security**: Secured endpoints with Spring Security.
*   **Data Persistence**: Spring Data JPA integrating with MySQL database.
*   **Views**: Thymeleaf for dynamic HTML templates.
*   **Data Validation**: Integrated validation constraints.

## Tech Stack

*   **Java**: 25
*   **Framework**: Spring Boot 4.1.0
*   **Database**: MySQL
*   **Template Engine**: Thymeleaf
*   **Build Tool**: Maven
*   **Other**: Lombok for boilerplate code reduction

## Getting Started

### Prerequisites
 
*   Java Development Kit (JDK) 25 or higher
*   Maven 3.x
*   MySQL Server (Running on port 3307)

### Database Setup

The application is configured to automatically create the database if it doesn't exist, but ensure your MySQL server is running on `localhost:3307`.

*   **Database Name**: `landdb`
*   **Username**: `root`
*   **Password**: *(empty by default)*

You can update these configurations in `src/main/resources/application.properties` if your local setup differs.

### Running the Application

1.  Clone the repository (if applicable).
2.  Navigate to the project root directory.
3.  Build the project using Maven:
    ```bash
    mvn clean install
    ```
4.  Run the Spring Boot application:
    ```bash
    mvn spring-boot:run
    ```

The application will start on port `8082`. You can access it at `http://localhost:8082`.

## Project Structure

*   `config/`: Configuration classes (Security, etc.)
*   `controller/`: Web and API controllers handling incoming requests.
*   `entity/`: JPA Entities mapping to database tables.
*   `repository/`: Spring Data JPA Repositories for database operations.
*   `service/`: Business logic services.

## REST API
*   GET `/api/lands` - List lands (with pagination)
*   POST `/api/lands/save` - Add land
*   DELETE `/api/lands/{id}` - Remove land