# Fase 1: Compilazione (Build)
FROM maven:3.8.4-openjdk-17-slim AS build
COPY . /usr/src/app
WORKDIR /usr/src/app
# Compiliamo il progetto saltando i test per velocità
RUN mvn package -DskipTests

# Fase 2: Esecuzione (Run)
FROM openjdk:17-jdk-slim
WORKDIR /deployments
# Copiamo solo il necessario dalla fase di build
COPY --from=build /usr/src/app/target/quarkus-app/ .

EXPOSE 8080

# Comando di avvio che accetta la variabile d'ambiente PORT di Render
CMD ["java", "-Dquarkus.http.port=8080", "-jar", "quarkus-run.jar"]
