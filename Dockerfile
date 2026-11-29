# ---------- Etapa 1: compilar o projeto ----------
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
RUN mvn -B -q clean package -DskipTests

# ---------- Etapa 2: imagem final, so com o necessario para rodar ----------
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

# Perfil de producao + ajustes de memoria (planos gratuitos tem pouca RAM) + fuso do Brasil
ENV SPRING_PROFILES_ACTIVE=prod
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=70 -XX:+UseSerialGC -Duser.timezone=America/Sao_Paulo"

ENTRYPOINT ["java", "-jar", "app.jar"]
