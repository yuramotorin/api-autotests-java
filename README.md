# API Autotests (Java)

Automated REST API tests for [Swagger Petstore v3](https://github.com/swagger-api/swagger-petstore), self-hosted in Docker.

> 🚧 Work in progress

## Stack
Java 21 · Maven · JUnit 5 · RestAssured · AssertJ · Jackson · GitHub Actions

## Run
```bash
mvn test -Dbase.url=http://<host>:8080/api/v3
```

## Definition of done
- [ ] CRUD coverage for /pet, /store, /user (positive + negative)
- [ ] Data-driven tests (parameterized)
- [ ] JSON schema validation
- [ ] Allure report
- [ ] CI: tests run on every push, report published