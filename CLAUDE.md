# CLAUDE.md

## Available skills

| Skill | Ubicación | Propósito |
|---|---|---|
| `spring-boot-best-practices` | `.claude/skills/spring-boot-best-practices/` | Crea proyectos Spring Boot desde start.spring.io (Maven, Java 25, Boot 4.1.2+, `application.properties`, Maven Wrapper) con capas controllers / services (interface + impl) / repositories / models, DTOs record y Mapper; agrega JPA + PostgreSQL y vistas Thymeleaf + Tailwind solo bajo demanda. |

## Skill trigger rules

Usa `spring-boot-best-practices` cuando el usuario:

- pida crear una API básica o un proyecto **Spring Boot**;
- pida crear un monolito **Spring Web** / Spring MVC con vistas (Thymeleaf);
- pida crear, agregar o modificar un **entity, DTO, mapper, repository, service o controller** de Spring;
- pida agregar **JPA, Hibernate o PostgreSQL** (u otra dependencia de Initializr) a un proyecto Spring.

Reglas clave del skill:

- JPA y PostgreSQL **no** se incluyen por defecto al crear el proyecto; solo cuando se piden.
- Ejecutar la app localmente con `./mvnw -DskipTests spring-boot:run` (Windows: `.\mvnw.cmd -DskipTests spring-boot:run`).

## Estructura del proyecto

Proyecto Spring Boot generado con el skill (Spring Boot 4.2.0, Java 25, Maven, sin JPA/PostgreSQL por ahora).

- `groupId`: `com.alexis.course.claude.springboot` · `artifactId`: `2-spring-di`
- Package base: `com.alexis.course.claude.springboot.springdi.app` (clase principal `SpringDiApplication`)
- Dependencias: web, validation, springdoc-openapi, devtools, actuator

```
2-spring-di/
├── pom.xml
├── mvnw, mvnw.cmd, .mvn/wrapper/           # Maven Wrapper (usar siempre en lugar de mvn)
├── src/main/java/com/alexis/course/claude/springboot/springdi/app/
│   ├── SpringDiApplication.java
│   ├── controllers/     # @RestController (y controllers/web/ si hay vistas Thymeleaf)
│   ├── services/        # interface + Impl
│   ├── repositories/    # JpaRepository (o en memoria si no hay JPA)
│   ├── models/          # entidades
│   ├── dto/             # records request/response
│   ├── mappers/         # @Component entity <-> dto
│   └── exceptions/      # ResourceNotFoundException + GlobalExceptionHandler
├── src/main/resources/application.properties
├── src/test/java/com/alexis/course/claude/springboot/springdi/app/SpringDiApplicationTests.java
├── README.md            # documentación y uso; actualizar tras cada cambio
└── .claude/skills/spring-boot-best-practices/
```

Compilar: `.\mvnw.cmd -q -DskipTests compile`.
