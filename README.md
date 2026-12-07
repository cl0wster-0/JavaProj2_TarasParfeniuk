# JavaProj2_TarasParfeniuk

Task 2 for the Java course at Vistula University.
Author: Taras Parfeniuk, 76609

## What the app does

This is a REST API application, only the backend, there is no frontend at all.
It keeps products in a database and gives five endpoints to work with them:

| Method | Path | What it does | Status |
|---|---|---|---|
| POST | /api/v1/products | creates a product | 201 Created |
| GET | /api/v1/products/{id} | returns one product | 200 OK |
| GET | /api/v1/products | returns all products | 200 OK |
| PUT | /api/v1/products/{id} | updates a product | 200 OK |
| DELETE | /api/v1/products/{id} | deletes a product | 204 No Content |

If the id does not exist, the app does not return 500. `ProductNotFoundException`
is thrown and the class with `@ControllerAdvice` catches it and returns 404 with a
readable message.

The API is documented with Swagger UI and the data is kept in an H2 in-memory
database through Spring Data JPA and Hibernate.

## Technologies

* Java 27
* Spring Boot 4.2.0 (`spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`, DevTools)
* H2 Database (in memory)
* springdoc-openapi for Swagger UI
* Maven, with the Maven Wrapper included in the project
* JUnit 5 for the test
* Git and IntelliJ IDEA

## Project files

```
src/main/java/pl/edu/vistula/JavaProj2_TarasParfeniuk/
    JavaProj2TarasParfeniukApplication.java        main class, @SpringBootApplication
    product/
        api/ProductController.java                 @RestController, takes requests
        api/request/ProductRequest.java            body of a POST request
        api/request/UpdateProductRequest.java      body of a PUT request (name and id)
        api/response/ProductResponse.java          what the API sends back
        domain/Product.java                        @Entity, the products table
        repository/ProductRepository.java          @Repository, extends JpaRepository
        repository/OldProductRepository.java       the old HashMap version, kept as a copy
        service/ProductService.java                @Service, business logic
        support/ProductMapper.java                 @Component, maps objects
        support/ProductExceptionSupplier.java      supplies the exception
        support/ProductExceptionAdvisor.java       @ControllerAdvice, returns 404
        support/exception/ProductNotFoundException.java
    shared/api/response/ErrorMessageResponse.java  POJO with the error message

src/main/resources/
    application.properties                         H2 and Hibernate configuration
```

## How to run

```
mvnw.cmd spring-boot:run
```

On Linux or macOS use `./mvnw spring-boot:run` instead. Java 27 is needed, Maven is not,
because the wrapper is in the project.

Then open:

* Swagger UI: http://localhost:8080/swagger-ui/index.html
* documentation in json: http://localhost:8080/v3/api-docs
* H2 console: http://localhost:8080/console/ with JDBC URL `jdbc:h2:mem:testdb`

To run the test:

```
mvnw.cmd test
```

## Why ProductRepository is empty

`ProductRepository` has no code inside, but `ProductService` still calls `save`,
`findById`, `findAll` and `deleteById` on it. This works because the interface extends
`JpaRepository<Product, Long>`, and these methods are already declared in the interfaces
that `JpaRepository` extends (`CrudRepository`, `ListCrudRepository`,
`PagingAndSortingRepository`), so they belong to my interface too and the code compiles.

I also do not write the implementation. When the application starts, Spring Data JPA finds
every interface that extends `Repository` and creates a proxy object for it
(`SimpleJpaRepository`), and that object is injected into `ProductService`. It uses the JPA
`EntityManager`, and Hibernate turns the calls into SQL, which can be seen in the console
because of `logging.level.org.hibernate.SQL=DEBUG`.

## Screenshots

### 1. Swagger UI

`http://localhost:8080/swagger-ui/index.html`

The title and description come from the `@OpenAPIDefinition` annotation on the main class.
All five endpoints of `product-controller` and the schemas are listed.

![Swagger UI](docs/screenshots/01-swagger-ui.png)

### 2. POST, creating a product

The body `{ "name": "one" }` is sent to `/api/v1/products`. Spring rewrites it into a
`ProductRequest` object, the mapper turns it into a `Product`, the repository saves it and
the generated id comes back. The status is 201 Created.

![POST request](docs/screenshots/02-post-created.png)

### 3. GET, all products

After creating three products, `/api/v1/products` returns the whole list with status 200.
No exception handling is needed here, because an empty database simply gives an empty list.

![GET all products](docs/screenshots/03-get-all.png)

### 4. PUT, updating a product

Product number 2 is updated to the name `twoAfterUpdate`. The service finds the product
first, the mapper with two parameters writes the new name onto it and the repository saves
it again.

![PUT request](docs/screenshots/04-put-updated.png)

### 5. DELETE

Product number 3 is deleted. The method returns nothing, only the status 204 No Content,
which means the request was done but there is no body in the response.

![DELETE request](docs/screenshots/05-delete.png)

### 6. Product that does not exist

Asking for id 99 gives 404 with the message from `ProductNotFoundException`, instead of the
500 error that we would get without the `@ControllerAdvice` class.

![404 Not Found](docs/screenshots/06-not-found.png)

### 7. Final test in the H2 console

`http://localhost:8080/console/` with JDBC URL `jdbc:h2:mem:testdb` and the query
`SELECT * FROM PRODUCTS;`.

The table shows the result of all the operations above: product 1 was created, product 2
was created and then renamed to `twoAfterUpdate`, and product 3 was created and then
deleted, so only two rows are left.

![H2 console](docs/screenshots/07-h2-console.png)
