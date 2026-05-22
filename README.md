# springboot-mysql-docker-compose

Spring Boot REST API backed by MySQL.

## Run with Docker Compose

```bash
docker compose up --build
```

If your Docker installation uses the legacy command, run:

```bash
docker-compose up --build
```

## Endpoints

Create a book:

```bash
curl -X POST http://localhost:8080/add \
  -H "Content-Type: application/json" \
  -d '{"bookId":1,"bookName":"Clean Code","author":"Robert C. Martin"}'
```

Fetch books:

```bash
curl http://localhost:8080/fetch
```

## Local development

The default datasource points at MySQL on `localhost:3306`. You can override it with:

```bash
SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/test ./mvnw spring-boot:run
```
