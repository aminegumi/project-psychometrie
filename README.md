# Spring Boot CI/CD Starter

A minimal stateless Java 17 / Spring Boot HTTP service, not a psychometric application. No database or external credentials are required to run it. Unused JPA/MySQL dependencies were removed because the scaffold contains no domain entities.

## Local development

```bash
mvn verify
mvn spring-boot:run
curl http://localhost:8085/api/v1/hello
curl http://localhost:8085/actuator/health
```

Expected responses: Backend OK and health UP. Other endpoints are denied, including detailed Actuator data. No cross-origin access is enabled. This is a starter, not a production authentication system.

## Container

```bash
docker compose up --build -d
curl http://localhost:8085/actuator/health
docker compose down
```

The port is mapped to loopback. The image uses a non-root UID, read-only filesystem and temporary /tmp in Compose.

## Automation

- Maven verify with HTTP contract tests and JaCoCo reports.
- Docker build and actual runtime checks of health, hello, denied endpoints and non-root configuration.
- CodeQL analysis and Dependabot configuration.
- Manual optional GHCR publication and Sonar scan. Neither publication nor Sonar is executed automatically; Sonar requires configured secrets and project key.

[Maven verification](https://github.com/aminegumi/spring-boot-cicd-starter/actions/runs/48355548112) and [Docker runtime verification](https://github.com/aminegumi/spring-boot-cicd-starter/actions/runs/48355548104) both passed before [PR #16](https://github.com/aminegumi/spring-boot-cicd-starter/pull/16) was merged. The tested image was uploaded as a workflow artifact with seven-day retention. CodeQL, Sonar and GHCR publication were not verified in these two runs. No external deployment or registry publishing is claimed.
