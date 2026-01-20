# Hospital Management System

A Java Full Stack web application developed using **Spring Boot**, **Thymeleaf**, and **MySQL** to manage hospital operations such as patient records, doctor details, appointments, and secure user authentication.

This project is developed as an academic project to demonstrate real-world hospital management workflows using modern Java web technologies.

---

## 📌 Project Overview

The Hospital Management System is a web-based application designed to automate hospital activities.  
It replaces traditional manual processes with a digital system that improves efficiency, accuracy, and data security.

The system provides:
- Secure user authentication
- Patient management
- Doctor management
- Appointment scheduling
- Role-based access control

---

## 🛠 Technologies Used

### Backend
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- Lombok
- Validation API

### Frontend
- Thymeleaf
- HTML
- CSS
- Bootstrap

### Database
- MySQL

---

## 🧩 Project Modules

- **Authentication Module**
  - Secure login using Spring Security
  - Role-based authorization

- **Patient Management Module**
  - Add, view, update, and delete patient records

- **Doctor Management Module**
  - Manage doctor details and specialties

- **Appointment Management Module**
  - Schedule and manage patient appointments

---

## 🏗 Project Architecture

The application follows the **Model-View-Controller (MVC)** architecture:

- **Model** – Entity classes mapped to database tables
- **View** – Thymeleaf templates for UI rendering
- **Controller** – Handles user requests and responses
- **Repository** – Spring Data JPA repositories for database operations

---

## 🗄 Database Design

The project uses a MySQL relational database with the following tables:
- User
- Patient
- Doctor
- Appointment

Spring Data JPA is used to perform CRUD operations without writing manual SQL queries.

---

## ▶ How to Run the Project

### Prerequisites
- Java JDK 17 or above
- MySQL Database
- Maven
- IntelliJ IDEA / Eclipse / VS Code

### Steps to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/Nehakatara16/hospitalmanagementsystem2.git
