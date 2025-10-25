# Usar imagen base de OpenJDK 17 como pide el laboratorio
FROM openjdk:17-jdk-slim

# Crear directorio de trabajo en el contenedor
WORKDIR /app

# Copiar el archivo JAR de la aplicación al contenedor
COPY target/Laboratorio7-0.0.1-SNAPSHOT.jar app.jar

# Exponer el puerto 8080
EXPOSE 8080

# Definir el entrypoint para ejecutar la aplicación Spring Boot
ENTRYPOINT ["java", "-jar", "app.jar"]