This is a Movie Management API built with Spring Boot. It provides CRUD operations on a movie entity (create, read, update, delete) and
demonstrates unit testing, API documentation with Swagger/OpenAPI, and persistence with H2 in-memory database.


Tech stack:
- Java 17
- Spring Boot 3
- Spring Data JPA
- H2 Database
- springdoc-openapi (Swagger UI)
- JUnit + MockMvc (unit and integration tests)

- GET /movies — List all movies
- GET /movies/{id} — Get a movie by ID
- POST /movies — Create a new movie
- PUT /movies/{id} — Update an existing movie
- DELETE /movies/{id} — Delete a movie by ID


How to run: 
1. Clone the repository
2. Navigate into the project folder
3. Run: mvn spring-boot:run
4. The app will start on http://localhost:8080



Swagger UI is available at:
http://localhost:8080/swagger-ui/index.html

Testing
Run all tests with: mvn test


