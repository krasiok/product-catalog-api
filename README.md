# Product Catalog API

RESTful API backend built with Spring Boot. The application provides endpoints to manage a product catalog and producers, utilizing a JSON-based approach for dynamic product attributes.

##  Technologies & Requirements
* **Java 21** (Required)
* **Spring Boot 3.2.5**
* **H2 Database** (In-memory)
* **Liquibase** (Database Migrations)
* **Lombok** (Builder pattern & Boilerplate reduction)
* **JUnit 5 & Mockito** (Testing suite)

##  Configuration
The application is pre-configured to run with an in-memory database. All tables are automatically created by Liquibase on startup.

* **Port:** `8081`
* **JDBC URL:** `jdbc:h2:mem:productdb`
* **H2 Console:** `http://localhost:8081/h2-console` (Username: `admin`, Password: blank)

##  How to Run
The project uses the **Maven Wrapper**, so you don't need to have Maven installed globally.

**Using Terminal:**
1. Clone the repository.
2. In the root directory, run:
   * **Windows (PowerShell):** `.\mvnw.cmd spring-boot:run`
   * **Windows (CMD):** `mvnw.cmd spring-boot:run`
   * **macOS/Linux:** `./mvnw spring-boot:run`

##  API Summary

### Producers (`/api/producers`)
* `GET /api/producers` - All producers.
* `POST /api/producers` - Add new (Validation: name cannot be blank).
* `PUT /api/producers/{id}` - Update details.
* `DELETE /api/producers/{id}` - Safe delete (Returns `409 Conflict` if products are attached).

### Products (`/api/products`)
* `GET /api/products` - All products.
* `GET /api/products?producerId={id}` - Filter by producer.
* `POST /api/products` - Create product.
* `PUT /api/products/{id}` - Update product.
* `DELETE /api/products/{id}` - Remove product.
  
