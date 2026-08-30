# Directrices y Arquitectura del Proyecto: Veterinaria

## 1. Stack Tecnológico
- **Lenguaje**: Java 21 (Eclipse Temurin)
- **Framework**: Spring Boot con Maven
- **Base de Datos**: MySQL 8.0
- **Migraciones**: Liquibase usando exclusivamente archivos `.yaml` / `.yml` (`db.changelog-master.yaml`)
- **Mappers & Boilerplate**: MapStruct (`1.6.3`) + Lombok (`1.18.36`) con `lombok-mapstruct-binding`

## 2. Arquitectura Hexagonal (Puertos y Adaptadores)
Toda nueva funcionalidad debe respetar estrictamente la separación de capas:

- **`domain`** (`com.practicas.app.domain`):
  - `model/`: Entidades de negocio puras y Value Objects. **Sin anotaciones de JPA ni frameworks.**
  - `port/in/`: Interfaces que definen los casos de uso (Driving Ports).
  - `port/out/`: Interfaces que definen operaciones requeridas hacia el exterior (Driven Ports / Repositorios / Clientes).
- **`application`** (`com.practicas.app.application`):
  - `usecase/`: Implementaciones de la lógica de negocio y orquestación de casos de uso.
- **`infrastructure`** (`com.practicas.app.infrastructure`):
  - `adapter/in/rest/`: Controladores REST, DTOs de API y Mappers HTTP.
  - `adapter/out/persistence/`: Entidades JPA, Repositorios Spring Data, Mappers de persistencia e implementaciones de puertos de salida.
  - `config/`: Beans de configuración de Spring Boot.

## 3. Entorno Docker y Desarrollo
- **Separación de Servicios**:
  - `veterinaria-app`: Contenedor Java 21 independiente (API en puerto 8080, Debugger remoto en puerto 5005).
  - `veterinaria-mysql`: Contenedor MySQL 8.0 aislado (puerto 3306).
  - `veterinaria-adminer`: Gestor visual de base de datos en puerto 8081 (`http://localhost:8081`).
- **Modo Watch**: Soporte nativo para recarga automática con `docker compose up --watch`.
- **Debugging**: Habilitado mediante JDWP (`JAVA_OPTS: "-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005"`).
