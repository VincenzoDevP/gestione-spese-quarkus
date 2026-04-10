# Fase 1: Build
FROM eclipse-temurin:17-jdk AS build
WORKDIR /usr/src/app

COPY .mvn/ .mvn
COPY mvnw pom.xml ./
COPY src ./src

RUN chmod +x mvnw
RUN ./mvnw package -DskipTests

# Fase 2: Run
FROM eclipse-temurin:17-jre
WORKDIR /deployments

COPY --from=build /usr/src/app/target/quarkus-app/ ./

EXPOSE 8080

CMD sh -c 'java -Dquarkus.http.host=0.0.0.0 -Dquarkus.http.port=${PORT:-8080} -jar quarkus-run.jar'
