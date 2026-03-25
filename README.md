# Petshop Microservices Application

A scalable data management system for pets and their owners. The project has a fault-tolerant microservice architecture
with asynchronous communication through message brokers and a security system.

## Project Structure

The application consists of four main modules:

### 1. Shared Module

- Contains messages and Rabbit config
- Used by all other services as a dependency

### 2. Gateway Service

- Acts as the API gateway
- Handles authentication and authorization
- Routes requests to appropriate microservices
- Provides REST API endpoints for clients

### 3. Owner Service

- Manages owner-related operations
- Handles owner registration and profile management
- Stores owner information

### 4. Pet Service

- Manages pet-related operations
- Handles pet registration and updates
- Stores pet information and their relationships with owners

## Technologies Used

- Java
- Spring Boot
- Spring Security
- RabbitMQ for inter-service communication
- Gradle for dependency management
- PostgreSQL (database)

## API Documentation

The API documentation is available through Swagger UI when running the gateway service:
`http://localhost:8080/swagger-ui.html`

## Architecture

This application follows a microservices architecture pattern:

- Services communicate asynchronously using Kafka
- Each service has its own database
- The Gateway service handles authentication and routes requests
- Services are independently deployable and scalable

## Security

The project has Spring Security configured with role separation (Admin/User). Implemented the logic of access rights
differentiation at the business logic level, preventing access to other people's data.