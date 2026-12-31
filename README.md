# Java Full Stack Task Manager

A small CRUD application built with **Java 8, Spring Boot 2.7, Spring MVC, Thymeleaf, Spring Data JPA and H2**.

## Features
- Add a task with title and optional description
- View all tasks
- Mark a task completed or pending
- Delete a task
- Dashboard counts for total, completed and remaining tasks
- H2 file database (data remains after application restart)

## Requirements
- JDK 8 or later
- Maven 3.6+

## Run the application

Open a terminal in this project folder:

```bash
mvn spring-boot:run
```

Open: http://localhost:8080

Alternatively, package and run:

```bash
mvn clean package
java -jar target/task-manager-1.0.0.jar
```

## H2 database console
Open http://localhost:8080/h2-console

Use these settings:
- JDBC URL: `jdbc:h2:file:./data/taskdb`
- User Name: `sa`
- Password: leave blank

## Project structure

```text
src/main/java/com/example/taskmanager/
├── TaskManagerApplication.java
├── controller/TaskController.java
├── model/Task.java
└── repository/TaskRepository.java

src/main/resources/
├── application.properties
├── static/css/style.css
└── templates/index.html
```

## Request flow

Browser -> Thymeleaf page -> TaskController -> TaskRepository -> H2 Database

The controller handles browser requests, the repository performs database operations, and Thymeleaf renders the HTML page.
