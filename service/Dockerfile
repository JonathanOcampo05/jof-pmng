# --- ETAPA 1: Compilacion ---
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Primero el pom para aprovechar la cache de dependencias
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Codigo fuente y compilacion (sin pruebas)
COPY src ./src
RUN mvn clean package -DskipTests -B

# --- ETAPA 2: Ejecucion ---
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

# Puerto interno de Spring Boot (ENV_SERVER_PORT)
EXPOSE 8080

ENTRYPOINT ["java", "-XX:+EnableDynamicAgentLoading", "-jar", "app.jar"]
