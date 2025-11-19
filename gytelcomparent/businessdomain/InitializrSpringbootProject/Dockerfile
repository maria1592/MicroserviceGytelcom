# ===== Dockerfile para Spring Boot 3 - JRE 17 Alpine con rootless =====

# Imagen base: JRE 17 Alpine
FROM eclipse-temurin:17-jre-alpine

# ===== ARG para recibir el JAR =====
ARG JAR_FILE=app.jar

# ===== Variables de entorno =====
ENV JAVA_OPTS=""
ENV SPRING_PROFILES_ACTIVE=prod

# ===== Crear grupo y usuario rootless =====
RUN addgroup -S devopsc \
    && adduser -S -G devopsc -h /home/admin -s /bin/sh admin \
    && mkdir /app \
    && chown -R admin:devopsc /app

# ===== Copiar el JAR al contenedor =====
COPY ${JAR_FILE} /app/app.jar

# ===== Cambiar permisos mínimos =====
RUN chmod 500 /app/app.jar

# ===== Establecer directorio de trabajo =====
WORKDIR /app

# ===== Cambiar a usuario no root =====
USER admin

# ===== Puerto expuesto =====
EXPOSE 8080

# ===== Comando por defecto =====
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]

# ===== Medidas mínimas de seguridad incluidas =====
# - Rootless (USER admin)
# - Permisos mínimos del JAR
# - Variables de entorno parametrizables
# - Directiva WORKDIR para evitar usar rutas sensibles
