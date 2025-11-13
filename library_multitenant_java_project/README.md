
# Multi-Tenant Library & Bookstore Platform (Java - Spring Boot)

This is a starter **Multi-Tenant Library & Bookstore** platform built with **Spring Boot** (Java 17) for demo/resume purposes.

## Features included in starter
- Tenant management (multi-tenant data segregation)
- Basic User model with roles (ADMIN, LIBRARIAN, CUSTOMER)
- Book catalog per-tenant
- Borrow/return endpoints with stock management
- In-memory H2 database for quick demo + sample seed data
- OpenAPI (Swagger) UI available at `/swagger-ui.html`

## Run locally
1. Java 17+ installed
2. Build & run:
   ```bash
   mvn spring-boot:run
   ```
3. H2 console: http://localhost:8080/h2-console (jdbc url: `jdbc:h2:mem:librarydb`)
4. OpenAPI UI: http://localhost:8080/swagger-ui.html

## Resume bullets
- Implemented a multi-tenant Library & Bookstore starter in Java Spring Boot with tenant-scoped catalog, borrowing workflows, and sample data for rapid demos.
- Built REST APIs for tenant, user, book, and borrow operations; used H2 for quick setup and OpenAPI for API exploration.

