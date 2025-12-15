# ---- Étape 1 : Build Maven ----
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Copier le pom.xml et télécharger les dépendances (cache Docker)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copier le code source
COPY src ./src

# Compiler et packager l'application
RUN mvn clean package -DskipTests

# ---- Étape 2 : Image de production ----
FROM eclipse-temurin:17-jdk

WORKDIR /app

# Copier le jar compilé depuis l’étape 1
COPY --from=build /app/target/regles-agro-1.0.0.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
