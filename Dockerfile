FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY pom.xml ./
RUN mvn -B -q dependency:go-offline
COPY src ./src
RUN mvn -B -q -DskipTests package

FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
RUN useradd -r -u 10001 appuser
COPY --from=build /workspace/target/spring-boot-cicd-starter-0.0.1-SNAPSHOT.jar /app/app.jar
USER 10001
EXPOSE 8085
ENTRYPOINT ["java","-jar","/app/app.jar"]
