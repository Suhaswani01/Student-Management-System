# Student Management System

A simple **Student Management System** web application built with **Spring Boot**, **Thymeleaf**, and **MySQL**. It allows you to manage student records (add, view, update, delete) through a clean web interface.

## 🚀 Tech Stack

- **Java 21**
- **Spring Boot 3.4.1**
  - Spring Web
  - Spring Data JPA
  - Thymeleaf (server-side templating)
- **MySQL** (database)
- **Maven** (build tool)
- **Docker** (containerization support)

## ✨ Features

- Add new student records
- View list of all students
- Update existing student details
- Delete student records
- Data persistence using MySQL and JPA

## 📁 Project Structure

```
Student-Management-System/
├── .mvn/wrapper/          # Maven wrapper files
├── src/                   # Source code (controllers, models, repositories, templates)
├── DockerFile             # Docker configuration
├── pom.xml                # Maven project dependencies
├── mvnw / mvnw.cmd        # Maven wrapper scripts
└── README.md
```

## ⚙️ Prerequisites

Before running the project, make sure you have:

- Java 21+ installed
- Maven (or use the included `mvnw` wrapper)
- MySQL server running locally or remotely

## 🔧 Setup & Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/Suhaswani01/Student-Management-System.git
   cd Student-Management-System
   ```

2. **Configure the database**

   Update your MySQL credentials in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/student_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **Build the project**
   ```bash
   ./mvnw clean install
   ```

4. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

5. **Open in browser**
   ```
   http://localhost:8080
   ```

## 🐳 Running with Docker

```bash
docker build -t student-management-system .
docker run -p 8080:8080 student-management-system
```

## 🤝 Contributing

Contributions are welcome! Feel free to fork this repo, create a feature branch, and submit a pull request.

## 📄 License

This project is open source and available for learning and personal use.

## 👤 Author

**Suhaswani01**
[GitHub Profile](https://github.com/Suhaswani01)
