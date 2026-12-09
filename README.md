# Student-Management-REST-API-Using-Spring-Boot

**Name:** Saiba Khan
**Student ID:** It-24006
**Course:** Software Engineering and Project Management
**Department:** ICT  
**Date:** December 2026  

---

## 1. Introduction

REST (Representational State Transfer) is an architectural style for building web services in which resources are identified by URLs and manipulated using standard HTTP methods such as GET, POST, PUT and DELETE. Data is usually exchanged in JSON format.

This project is a simple RESTful web application, built with Java and Spring Boot, that manages student information. It supports the four basic CRUD operations (Create, Read, Update, Delete) through REST API endpoints. Students are stored in memory using a `LinkedHashMap`, so no database is required. The API was tested with Postman.

**Technologies used**

| Tool | Purpose |
|---|---|
| Java | Programming language |
| Spring Boot | Application framework |
| Spring Web | REST controllers and HTTP handling |
| Spring Validation | Input validation (bonus) |
| Maven | Build and dependency management |
| IntelliJ IDEA Ultimate | Development environment |
| Postman | API testing |

**Bonus features implemented**

- Appropriate HTTP status codes (200, 201, 400, 404, 409)
- Basic validation of student data (required fields and valid email)
- `ResponseEntity` used to customize responses

---

## 2. Project Structure


```
studentapi/
├── src/main/java/com/example/studentapi/
│   ├── StudentapiApplication.java
│   ├── controller/
│   │   └── StudentController.java
│   └── model/
│       └── Student.java
├── src/main/resources/
│   └── application.properties
├── docs/
│   └── screenshots/
├── pom.xml
└── README.md
```

| File | Description |
|---|---|
| `StudentapiApplication.java` | Entry point that starts the Spring Boot application on port 8080. |
| `Student.java` | Model class with the fields `id`, `name`, `email`, `department` and `semester`. It has validation annotations (`@NotNull`, `@NotBlank`, `@Email`), a no-argument constructor, an all-argument constructor, and getters and setters. |
| `StudentController.java` | `@RestController` mapped to `/api/students`. It holds the in-memory storage and implements all five endpoints using `ResponseEntity`. |
| `pom.xml` | Maven configuration with the Spring Web and Validation dependencies. |

---

## 3. API Endpoint Descriptions

| Method | Endpoint | Description | Success | Error |
|---|---|---|---|---|
| POST | `/api/students` | Add a new student | 201 Created | 400 Bad Request (invalid data), 409 Conflict (ID exists) |
| GET | `/api/students` | Get all students | 200 OK | none |
| GET | `/api/students/{id}` | Get a student by ID | 200 OK | 404 Not Found |
| PUT | `/api/students/{id}` | Update an existing student | 200 OK | 400 Bad Request, 404 Not Found |
| DELETE | `/api/students/{id}` | Delete a student | 200 OK | 404 Not Found |

**Sample request body (POST and PUT)**

```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```

**Implementation notes**

- `@RestController` and `@RequestMapping("/api/students")` define the base path for all endpoints.
- `@PostMapping`, `@GetMapping`, `@PutMapping` and `@DeleteMapping` map each HTTP method to a handler.
- `@RequestBody` converts the incoming JSON into a `Student` object, and `@PathVariable` reads the ID from the URL.
- `@Valid` triggers validation, and invalid input returns 400 Bad Request.
- `ResponseEntity` is used to return the correct status code with each response.
- Students are stored in a `Map<Integer, Student>`, with the student ID as the key.

---

## 4. Postman Testing

All tests were run against `http://localhost:8080`.

### 4.1 Add a student (POST)

`POST /api/students` returns **201 Created** with the new student in the response.

<img width="1127" height="690" alt="Screenshot 2026-12-09 184038" src="https://github.com/user-attachments/assets/6d3bac1a-8992-4627-af64-6ab2b81cf60b" />

<img width="1112" height="565" alt="Screenshot 2026-12-09 184106" src="https://github.com/user-attachments/assets/eb5a33f3-ce44-435e-a3ee-fcec56ece2bf" />



### 4.2 Get all students (GET)

`GET /api/students` returns **200 OK** with the list of all students.

<img width="950" height="637" alt="Screenshot 2026-12-09 184227" src="https://github.com/user-attachments/assets/8b0ccf82-277e-4461-a690-8ec967c3f367" />

<img width="1092" height="628" alt="Screenshot 2026-12-09 184243" src="https://github.com/user-attachments/assets/1012bd0c-efd4-46db-a56e-89ebf49af280" />



### 4.3 Get student by ID (GET)

`GET /api/students/101` returns **200 OK** with the matching student.

<img width="1098" height="695" alt="Screenshot 2026-12-09 184410" src="https://github.com/user-attachments/assets/a1b6b7c4-8ced-458f-8613-953460cdf5b4" />


### 4.4 Update a student (PUT)

`PUT /api/students/101` returns **200 OK**, and the semester is changed from `5th` to `6th`.

<img width="1151" height="721" alt="Screenshot 2026-12-09 184525" src="https://github.com/user-attachments/assets/d4cee966-9432-4a06-9cde-faed44e2cf72" />


### 4.5 Delete a student (DELETE)

`DELETE /api/students/101` returns **200 OK** with a success message.

<img width="1075" height="441" alt="Screenshot 2026-12-09 184613" src="https://github.com/user-attachments/assets/24de1843-bb25-40d0-9bda-e64760610de5" />


### 4.6 Bonus: student not found

`GET /api/students/999` returns **404 Not Found** because no such student exists.

<img width="1051" height="482" alt="image" src="https://github.com/user-attachments/assets/423a4ab5-a680-4910-8de5-2c7a15ed97de" />


### 4.7 Bonus: validation error

`POST /api/students` with an invalid email (`abc`) returns **400 Bad Request**.

<img width="1117" height="472" alt="image" src="https://github.com/user-attachments/assets/e7654217-961b-4453-bde9-60819fe34e96" />
<img width="1053" height="467" alt="Screenshot 2026-12-09 185708" src="https://github.com/user-attachments/assets/545b94a0-fc2e-42ee-b44c-721c067a08a7" />


---

## 5. Conclusion

In this assignment I built a Student Management REST API with Spring Boot. I learned how to create a Spring Boot project, write REST endpoints with `@RestController`, map HTTP methods to CRUD operations, and return proper status codes using `ResponseEntity`. I also added basic validation and tested every endpoint in Postman, which showed me how requests and responses work in a REST service.

The main limitation is that data is stored in memory, so all students are lost when the application restarts. A possible improvement is to connect a database such as MySQL using Spring Data JPA, which would make the data persistent and allow searching and pagination.

---

## How to Run

1. Open the project in IntelliJ IDEA.
2. Wait for Maven to import the dependencies.
3. Run `StudentapiApplication`.
4. The API is available at `http://localhost:8080/api/students`.
5. Test the endpoints with Postman using the sample JSON above.
