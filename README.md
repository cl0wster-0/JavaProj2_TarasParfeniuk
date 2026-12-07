# JavaProj2_TarasParfeniuk

Exercise 16, Task 2 (A-H). REST API application made with Spring Boot, only the
backend. Taras Parfeniuk, 76609, Java, mgr inz. Dominik Bielecki, Akademia
Finansow i Biznesu Vistula.

## Used dependencies

Spring Web, Spring Data JPA, H2 Database, Spring Boot DevTools (chosen in Spring
Initializr) and springdoc-openapi added later in pom.xml for Swagger UI.

## How to run

Run JavaProj2TarasParfeniukApplication from IntelliJ, or `mvnw.cmd spring-boot:run`.
The app starts on port 8080.

* Swagger UI: http://localhost:8080/swagger-ui/index.html
* API docs in json: http://localhost:8080/v3/api-docs
* H2 console: http://localhost:8080/console/ (JDBC URL jdbc:h2:mem:testdb)

## Endpoints

| Method | Path | Status |
|---|---|---|
| POST | /api/v1/products | 201 Created |
| GET | /api/v1/products/{id} | 200 OK |
| GET | /api/v1/products | 200 OK |
| PUT | /api/v1/products/{id} | 200 OK |
| DELETE | /api/v1/products/{id} | 204 No Content |

When the id does not exist the application returns 404 with a message instead of
500, because of ProductNotFoundException and the @ControllerAdvice class.

## Answer to the question from slide 62

ProductRepository is empty but ProductService can still call save, findById,
findAll and deleteById, because these methods are already declared in the
interfaces that JpaRepository extends (CrudRepository, ListCrudRepository,
PagingAndSortingRepository), so after extending JpaRepository<Product, Long> they
become part of our interface too and the code compiles.

They also work at runtime, because we do not write the implementation ourselves.
When the application starts, Spring Data JPA finds every interface that extends
Repository and creates a proxy object for it (SimpleJpaRepository), and this
object is injected into ProductService. SimpleJpaRepository uses the JPA
EntityManager, and Hibernate translates the calls into SQL, which we can see in
the console thanks to logging.level.org.hibernate.SQL=DEBUG.
