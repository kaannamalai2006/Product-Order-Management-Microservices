# Product-Order-Management-Microservices
# Product Order Management System – Microservices

## 📌 Project Overview

This project is a Microservices-based application developed using Java and Spring Boot. It manages product information and customer orders through independent services.

The application follows a distributed architecture using Spring Cloud, Netflix Eureka Service Discovery, and Spring Cloud API Gateway.

## 🏗️ Microservices Architecture

### 1. Product Service
- Add new products.
- Retrieve all products.
- Get product details by ID.
- Update product information.

### 2. Order Service
- Place customer orders.
- Retrieve order details.
- Fetch product information from Product Service.
- Calculate total order price.

### 3. Eureka Server
- Registers microservices.
- Provides service discovery.
- Helps services locate each other.

### 4. API Gateway
- Provides a single entry point for API requests.
- Routes requests to the appropriate microservice.

## 🛠️ Technologies Used

- Java 17
- Spring Boot
- Spring Cloud
- Spring Cloud Gateway
- Netflix Eureka
- Spring Data JPA
- MySQL
- WebClient
- Maven
- Eclipse IDE

## ✨ Key Features

- Microservices architecture.
- Independent Product and Order services.
- Service registration and discovery.
- API Gateway routing.
- REST API communication.
- MySQL database integration.
- Inter-service communication using WebClient.

## 📂 Project Structure

- Product Service
- Order Service
- Eureka Server
- API Gateway

## 👨‍💻 Author

Annamalai K A

## 🎯 Project Objective

To understand and implement Microservices architecture using Spring Boot and Spring Cloud, including service discovery, API Gateway, database integration, and communication between independent services.

To understand and implement Microservices architecture using Spring Boot and Spring Cloud, including service discovery, API Gateway, database integration, and communication between independent services.
