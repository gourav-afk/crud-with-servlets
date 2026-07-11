# Java Servlet CRUD Application

A foundational Java web application built to demonstrate core web mechanics using **pure Java Servlets** — no Spring Boot or external frameworks. This project handles HTTP requests manually, parses query parameters, constructs JSON responses via `StringBuilder`, and runs on an external Apache Tomcat server via a `.war` file deployment.

## 📖 Project Context & Motivation

This project was built to explore the first principles of Java backend development. While modern frameworks like Spring Boot abstract away the complexities of HTTP request handling, relying purely on annotations can obscure the underlying web architecture.

By manually implementing full CRUD operations (specifically extending capabilities with `doPut` and `doPatch`), managing the Tomcat deployment lifecycle, and handling raw request/response parsing, this application serves as a practical deep dive into the Jakarta Servlet API. It establishes the technical groundwork necessary to truly master Spring's `DispatcherServlet` and IoC container.

## 🚀 Features

*   **Core Servlet Mechanics:** Extends `HttpServlet` to override `doGet`, `doPost`, `doPut`, and `doPatch`/`doDelete` lifecycle methods.
*   **No-Framework JSON Handling:** Manually constructs and parses JSON responses instead of relying on Jackson or Gson.
*   **In-Memory Storage:** Uses a `HashMap<Integer, User>` as a mock database within the `UserService` layer to avoid JDBC boilerplate while learning servlet mapping.
*   **Manual Tomcat Deployment:** Packaged as a Web Archive (`.war`) via Maven and deployed directly to an external Apache Tomcat container.

## 🛠️ Tech Stack

*   **Language:** Java 24+
*   **API:** Jakarta Servlet API (v6.1.0)
*   **Server:** Apache Tomcat (v11.0.24)
*   **Build Tool:** Maven

## 📂 Project Structure

```text
src/main/java/in/strikes/
 ├── model/
 │    └── User.java           # POJO with id, name, email, mobile
 ├── service/
 │    └── UserService.java    # Business logic & in-memory HashMap DB
 └── servlet/
      ├── UserServlet.java    # Handles /users endpoints (GET, POST, PUT, PATCH, DELETE)
      └── HelloServlet.java   # Demonstrates init() and destroy() lifecycle
```

## ⚙️ Setup & Deployment

### 1. Build the WAR File
Ensure Maven is installed, then build the project from the root directory to generate the `crud-app.war` package.
```bash
mvn clean package
```

### 2. Deploy to Apache Tomcat
1. Copy the generated WAR file from the `target/` directory:
   ```bash
   cp target/crud-app.war /path/to/apache-tomcat/webapps/
   ```
2. Start the Tomcat server.
    * **Mac/Linux:** `./bin/catalina.sh run`
    * **Windows:** `.\bin\startup.bat`

Tomcat will automatically extract the WAR file and deploy the application at `http://localhost:8080/crud-app`.

## 📡 API Endpoints

**Base URL:** `http://localhost:8080/crud-app`

| HTTP Method | Endpoint         | Description                                                     |
|:------------|:-----------------|:----------------------------------------------------------------|
| **POST**    | `/users`         | Create a new user (Parameters: `id`, `name`, `email`, `mobile`) |
| **GET**     | `/users`         | Fetch all users                                                 |
| **GET**     | `/users?id={id}` | Fetch a specific user by ID                                     |
| **PUT**     | `/users?id={id}`         | Fully update an existing user by ID                             |
| **PATCH**   | `/users?id={id}`         | Partially update an existing user by ID                         |
| **DELETE**  | `/users?id={id}` | Delete an existing user by ID                                   |

*Note: In this implementation, data is passed via URL Request Parameters rather than a JSON body to demonstrate parameter extraction using `req.getParameter()`.*

## 🧠 What We Learned

Building this project without Spring Boot revealed the underlying mechanics of Java web development:
*   **Servlet Container Duties:** How Tomcat acts as a container, parsing raw HTTP streams into `HttpServletRequest` and `HttpServletResponse` objects.
*   **Tight Coupling:** Witnessed first-hand why Dependency Injection (IoC) in Spring is crucial; injecting `UserService` manually into `UserServlet` creates tight coupling.
*   **Boilerplate Fatigue:** Managing JSON parsing, content-type headers, and status codes manually highlights the heavy lifting Spring MVC's `@RestController` and `DispatcherServlet` do behind the scenes.