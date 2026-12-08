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
Es el ejemplo del curso de **inyección de dependencias (DI)**.

- `groupId`: `com.alexis.course.claude.springboot` · `artifactId`: `2-spring-di`
- Package base: `com.alexis.course.claude.springboot.springdi.app` (clase principal `SpringDiApplication`)
- Dependencias: web, validation, springdoc-openapi, devtools, actuator

```
2-spring-di/
├── pom.xml
├── mvnw, mvnw.cmd, .mvn/wrapper/           # Maven Wrapper (usar siempre en lugar de mvn)
├── src/main/java/com/alexis/course/claude/springboot/springdi/app/
│   ├── SpringDiApplication.java
│   ├── config/
│   │   └── AppConfig.java                  # @Bean List<Item>: itemsInvoice, itemsInvoiceSupermarket, itemsInvoiceJson, itemsInvoiceCsv
│   ├── controllers/
│   │   └── InvoiceController.java          # GET /api/invoices -> InvoiceDto
│   ├── qualifiers/
│   │   └── PurchaseLines.java              # calificador propio (@Qualifier meta-anotado) para la lista de la factura
│   ├── services/
│   │   ├── InvoiceService.java             # contrato
│   │   └── InvoiceServiceImpl.java         # recibe Invoice + InvoiceMapper por constructor
│   ├── models/
│   │   ├── Customer.java                   # @Component, datos desde customer.* (properties)
│   │   ├── Invoice.java                    # @Component, recibe Customer y List<Item> por constructor; getTotal()
│   │   ├── Item.java                       # POJO: product + quantity; getTotal()
│   │   └── Product.java                    # POJO: name, price (BigDecimal), createAt, updateAt
│   ├── dto/
│   │   ├── CustomerDto.java                # record(name, lastname)
│   │   ├── InvoiceDto.java                 # record(description, customer, items, total)
│   │   ├── ItemDto.java                    # record(product, quantity, total)
│   │   └── ProductDto.java                 # record(name, price), sin createAt/updateAt
│   ├── mappers/
│   │   └── InvoiceMapper.java              # Invoice/Customer/Item/Product -> DTOs
│   ├── repositories/                       # vacío (aún sin persistencia)
│   └── exceptions/                         # vacío
├── src/main/resources/
│   ├── application.properties              # Swagger UI, Actuator y datos de customer/invoice
│   ├── csv/items.csv                       # 10 items: name,price,quantity (UTF-8, con cabecera)
│   └── json/items.json                     # 8 items (product{name, price}, quantity) que usa la factura
├── src/test/java/com/alexis/course/claude/springboot/springdi/app/
│   ├── SpringDiApplicationTests.java       # contextLoads
│   ├── InvoiceInjectionTests.java          # inyección de Customer e items en Invoice, totales
│   └── InvoiceControllerTests.java         # MockMvc sobre GET /api/invoices
├── README.md            # documentación y uso; actualizar tras cada cambio
└── .claude/skills/spring-boot-best-practices/
```

Notas del proyecto:

- `Invoice` recibe `Customer` y la lista de items **por constructor**. `AppConfig` define cuatro beans
  `List<Item>`: `itemsInvoice` (oficina), `itemsInvoiceSupermarket` e `itemsInvoiceJson` (leída de
  `json/items.json` con el `JsonMapper` de Jackson 3, paquete `tools.jackson`) e `itemsInvoiceCsv`
  (leída de `csv/items.csv` con un parser propio: UTF-8, separador coma, sin comas en los nombres). `Invoice` recibe la
  lista marcada con el calificador propio `@PurchaseLines` (hoy `itemsInvoiceJson`); para usar otra
  lista se mueve `@PurchaseLines` a otro `@Bean` de `AppConfig`, sin tocar `Invoice`. `Product` e `Item` son POJOs, no beans.
- Las fechas `createAt`/`updateAt` de `Product` no se exponen en la API (regla del skill).
- `application.properties` se lee en ISO-8859-1: escribir tildes y ñ como escapes Unicode (`P\u00e9rez`).
- Los packages vacíos no se versionan en git hasta que tengan clases.

Compilar: `.\mvnw.cmd -q -DskipTests compile` · Tests: `.\mvnw.cmd test`.
