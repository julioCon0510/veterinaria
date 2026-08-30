# ==========================================
# Etapa 1: Build de la aplicacion
# ==========================================
FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app

# Copiar configuracion de Maven Wrapper y pom.xml para aprovechar cache de Docker
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

RUN chmod +x ./mvnw
# Descargar dependencias
RUN ./mvnw dependency:go-offline -B

# Copiar codigo fuente y compilar
COPY src ./src
RUN ./mvnw clean package -DskipTests -B

# ==========================================
# Etapa 2: Imagen final de ejecucion (Runtime)
# ==========================================
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Usuario no root por seguridad
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
USER appuser

# Copiar el JAR generado desde la etapa de compilacion
COPY --from=builder /app/target/*.jar app.jar

# Puerto expuesto por el contenedor
EXPOSE 8080

# Configuracion de JVM para entornos en contenedores
ENTRYPOINT ["sh", "-c", "java ${JAVA_OPTS} -XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0 -jar app.jar"]

