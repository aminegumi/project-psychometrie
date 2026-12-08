# Spring Boot CI/CD Starter

A minimal Spring Boot backend scaffold with an HTTP controller and automation definitions. It is not a completed psychometric assessment application.

## Components
- Maven wrapper, Spring Boot, Dockerfile and Docker Compose.
- GitHub Actions workflows for CI, CodeQL, Docker build/publication and Sonar analysis.
- Dependabot configuration.

## Key files
- [pom.xml](pom.xml)
- [Controller](src/main/java/project/api/v1/HelloController.java)
- [Workflow definitions](.github/workflows)

## Development
Use the JDK version declared in the Maven project and run ./mvnw test or ./mvnw spring-boot:run (mvnw.cmd on Windows). Workflow success and clean-environment setup have not been verified.

## Scope
An infrastructure and software engineering exercise; domain features and deployment validation remain outside the verified scope.
