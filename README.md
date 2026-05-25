# Hello API - Spring Boot Beginner Project

This is my first Spring Boot project created for learning REST APIs and Spring Boot fundamentals.

## Technologies Used

- Java 21
- Spring Boot
- Maven
- Eclipse IDE
- Spring Web

---

## Features

- Simple REST API
- Hello endpoint
- Employee endpoint
- Date endpoint
- Time endpoint

---

## API Endpoints

### Hello API

GET

```bash
http://localhost:8080/hello
```

Response:

```json
Hello Spring Boot
```

---

### Employee API

GET

```bash
http://localhost:8080/employee
```

Response:

```json
{
  "id": 1,
  "name": "Chanikya",
  "role": "Developer"
}
```

---

### Date API

GET

```bash
http://localhost:8080/date
```

---

### Time API

GET

```bash
http://localhost:8080/time
```

---

## Project Structure

```text
src/main/java
 ├── controller
 ├── model
 └── HelloApiApplication
```

---

## How to Run

1. Clone repository

```bash
git clone <your-repo-url>
```

2. Open project in Eclipse

3. Run:

```text
Run As → Spring Boot App
```

4. Open browser:

```bash
http://localhost:8080/hello
```

---

## Learning Goals

This project helped me learn:

- Spring Boot basics
- REST APIs
- Controllers
- JSON responses
- HTTP requests
- Maven project structure

---

## Author

Gattam Gnanendra
