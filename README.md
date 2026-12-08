# 2-spring-di

Workspace del curso de Spring Boot con Claude Code. Contiene el skill **`spring-boot-best-practices`**,
que genera y mantiene proyectos Spring Boot con una arquitectura por capas consistente.

> Este README se actualiza conforme avanza el proyecto. Ver [Historial de cambios](#historial-de-cambios).

## Contenido

- [Estado actual](#estado-actual)
- [Estructura del repositorio](#estructura-del-repositorio)
- [Requisitos](#requisitos)
- [El skill `spring-boot-best-practices`](#el-skill-spring-boot-best-practices)
- [Convenciones del proyecto generado](#convenciones-del-proyecto-generado)
- [Cómo ejecutar la aplicación](#cómo-ejecutar-la-aplicación)
- [Evaluaciones del skill](#evaluaciones-del-skill)
- [Historial de cambios](#historial-de-cambios)

## Estado actual

| Elemento | Estado |
|---|---|
| Skill `spring-boot-best-practices` | Terminado y evaluado (100% de verificaciones con skill vs. 52% sin skill) |
| Proyecto Spring Boot en este workspace | Generado (Spring Boot 4.2.0, Java 25), compila y pasa los tests |
| Componentes `Customer` e `Invoice` | Creados; `Invoice` recibe `Customer` y sus items por constructor |
| Items de la factura | `Item` (producto + cantidad) y `Product` (nombre, precio, createAt, updateAt) |
| Listas de items | Oficina (`itemsInvoice`), supermercado (`itemsInvoiceSupermarket`) y JSON (`itemsInvoiceJson`, 8 items, la que usa la factura) y CSV (`itemsInvoiceCsv`, 10 items) |
| Calificador propio `@PurchaseLines` | Marca la lista que recibe `Invoice` (hoy la del JSON) |
| Endpoint `GET /api/invoices` | Devuelve la factura con cliente, items y total como `InvoiceDto` |
| Persistencia (JPA/PostgreSQL) | No incluida (se agrega bajo demanda) |

## Estructura del repositorio

```
2-spring-di/
├── .gitignore                         # qué no se sube al repositorio
├── CLAUDE.md                          # skills disponibles y reglas de activación
├── README.md                          # este archivo
├── .gitattributes                     # finales de línea (generado por Initializr)
├── pom.xml                            # Spring Boot 4.2.0, Java 25
├── mvnw, mvnw.cmd, .mvn/wrapper/      # Maven Wrapper
├── src/main/java/com/alexis/course/claude/springboot/springdi/app/
│   ├── SpringDiApplication.java       # clase principal
│   ├── config/
│   │   └── AppConfig.java             # listas de items: oficina, supermercado, JSON y CSV
│   ├── controllers/
│   │   └── InvoiceController.java     # GET /api/invoices
│   ├── qualifiers/
│   │   └── PurchaseLines.java         # calificador propio para la lista de la factura
│   ├── services/
│   │   ├── InvoiceService.java        # contrato (interface)
│   │   └── InvoiceServiceImpl.java    # implementación
│   ├── models/
│   │   ├── Customer.java              # componente: cliente
│   │   ├── Invoice.java               # componente: factura (Customer e items por constructor)
│   │   ├── Item.java                  # línea: producto + cantidad
│   │   └── Product.java               # nombre, precio, createAt, updateAt
│   ├── dto/
│   │   ├── CustomerDto.java           # record
│   │   ├── InvoiceDto.java            # record (incluye items y total)
│   │   ├── ItemDto.java               # record
│   │   └── ProductDto.java            # record (sin fechas de auditoría)
│   ├── mappers/
│   │   └── InvoiceMapper.java         # componentes -> DTOs
│   ├── repositories/                  # vacío por ahora
│   └── exceptions/                    # vacío por ahora
├── src/main/resources/
│   ├── application.properties         # Swagger UI, Actuator y datos de ejemplo
│   ├── csv/items.csv                  # 10 items en archivo plano
│   └── json/items.json                # 8 items de la factura
├── src/test/java/com/alexis/course/claude/springboot/springdi/app/
│   ├── SpringDiApplicationTests.java  # arranque del contexto
│   ├── InvoiceInjectionTests.java     # inyección de Customer e items, totales
│   └── InvoiceControllerTests.java    # endpoint GET /api/invoices
└── .claude/skills/
    ├── spring-boot-best-practices/    # el skill
    │   ├── SKILL.md                   # instrucciones principales
    │   ├── scripts/
    │   │   ├── init_project.py        # crea el proyecto desde start.spring.io
    │   │   └── add_dependencies.py    # agrega dependencias bajo demanda
    │   ├── references/
    │   │   ├── layers.md              # plantillas por capa + application.properties
    │   │   └── thymeleaf-ui.md        # layout Thymeleaf + Tailwind
    │   └── evals/                     # casos de prueba del skill (solo local, no se versiona)
    └── spring-boot-best-practices-workspace/   # resultados de las evaluaciones (se puede borrar)
```

### Qué no se sube al repositorio (`.gitignore`)

- **Workspaces y evaluaciones de skills:** `.claude/skills/*-workspace/` y `.claude/skills/*/evals/`
  (casos de prueba y reportes). Solo se versiona el skill: `SKILL.md`, `scripts/` y `references/`.
- **Configuración local de Claude Code:** `.claude/settings.local.json` y `CLAUDE.local.md`.
- **Build:** `target/`, `HELP.md` y logs. El Maven Wrapper (`mvnw`, `mvnw.cmd`, `.mvn/wrapper/`) sí se versiona.
- **Archivos sensibles:** `.env` y `.env.*` (excepto `.env.example`), `application-local.properties`,
  certificados y keystores (`*.pem`, `*.key`, `*.p12`, `*.jks`…) y archivos de credenciales.
- **IDEs y sistema operativo:** `.idea/`, `.vscode/`, archivos de Eclipse/NetBeans, `.DS_Store`, `Thumbs.db`.

Para credenciales locales usa variables de entorno o un `.env` (ignorado), y documenta las variables
necesarias en un `.env.example` sin valores reales.

## Requisitos

- Java 25
- Python 3 (para los scripts del skill)
- Acceso a internet (start.spring.io y Maven Central)
- PostgreSQL, solo si el proyecto usa persistencia
- Maven **no** hace falta instalado: se usa el Maven Wrapper (`mvnw` / `mvnw.cmd`)

## El skill `spring-boot-best-practices`

### Cuándo se activa

Claude Code lo usa automáticamente cuando pides:

- crear una API básica o un proyecto **Spring Boot**;
- crear un monolito **Spring Web** con vistas HTML;
- crear, agregar o modificar un **entity, DTO, mapper, repository, service o controller**;
- agregar **JPA, Hibernate o PostgreSQL** (u otra dependencia de Initializr).

Ejemplos de prompts:

```text
Crea una API REST básica con Spring Boot para gestionar productos (nombre, descripción, precio y stock).
Agrega una entidad Customer con nombre, email y password persistida en PostgreSQL con JPA.
Necesito un monolito con Spring Web y vistas HTML para administrar tareas.
```

### Scripts

Crear el proyecto (el `artifactId` es el nombre del directorio):

```powershell
python .claude/skills/spring-boot-best-practices/scripts/init_project.py --dir . [--thymeleaf] [--jpa]
```

| Opción | Efecto |
|---|---|
| `--thymeleaf` | Agrega Thymeleaf y las carpetas de layout para un monolito web |
| `--jpa` | Agrega Spring Data JPA + PostgreSQL (solo si se pidió base de datos) |
| `--boot-version X.Y.Z` | Fuerza una versión de Spring Boot |
| `--force` | Sobrescribe archivos existentes |

Agregar dependencias a un proyecto ya creado (usa la misma versión de Boot del `pom.xml`):

```powershell
python .claude/skills/spring-boot-best-practices/scripts/add_dependencies.py --deps data-jpa,postgresql
```

## Convenciones del proyecto generado

**Build**

- Maven, packaging `jar`, Java 25, `application.properties` (no YAML), Maven Wrapper incluido.
- Spring Boot: última versión estable `>= 4.1.2` publicada en start.spring.io.
- `groupId`: `com.alexis.course.claude.springboot`; `artifactId`: nombre del directorio del workspace.
- Package base: `com.alexis.course.claude.springboot.{artifactId}.app`, sin guiones ni dígitos
  iniciales (`2-spring-di` → `...springboot.springdi.app`).

**Dependencias**

- Base: web, validation, springdoc-openapi (Swagger UI), devtools, actuator.
- Bajo demanda: `data-jpa` + `postgresql`, `thymeleaf`.
- Hash de passwords: `spring-security-crypto` (BCrypt), agregado a mano cuando un recurso tiene password.

**Capas**

| Package | Responsabilidad |
|---|---|
| `controllers` | Solo endpoints REST: valida con `@Valid`, delega en el servicio, devuelve DTOs |
| `controllers/web` | Controladores de vistas Thymeleaf (solo en monolitos web) |
| `services` | Interface + `Impl`; lógica de negocio, transacciones (con JPA) y conversión con el Mapper |
| `repositories` | Interfaces que extienden `JpaRepository` (o repositorio en memoria si no hay BD) |
| `models` | Entidades JPA con auditoría `createdAt` / `updatedAt` |
| `dto` | `record`; un mismo DTO para request y response, sin password ni timestamps |
| `mappers` | `@Component` explícito: `toDto`, `toEntity`, `updateEntity` |
| `exceptions` | `ResourceNotFoundException` + `GlobalExceptionHandler` (solo para `@RestController`) |

**Recursos con password:** el password se pide solo al crear, con un record de registro
(`CustomerRegistrationDto`) que recibe el `POST`. El DTO principal nunca incluye el password.

**Vistas web:** Thymeleaf con `layouts/base.html`, `fragments/header.html` (header + navbar) y
`fragments/footer.html`; HTML semántico (`header`, `main` centrado, `footer`) y Tailwind CSS por CDN.

## Cómo ejecutar la aplicación

Siempre con el Maven Wrapper:

```powershell
.\mvnw.cmd -DskipTests spring-boot:run
```

En Linux/macOS o Git Bash: `./mvnw -DskipTests spring-boot:run`.

Si el proyecto usa PostgreSQL, configura antes estas variables de entorno (tienen valores por defecto
para desarrollo local):

| Variable | Valor por defecto |
|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5432/<artifactId_en_snake_case>` |
| `DB_USERNAME` | `postgres` |
| `DB_PASSWORD` | `postgres` |

URLs útiles una vez arrancada:

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI: http://localhost:8080/v3/api-docs
- Health: http://localhost:8080/actuator/health
- Factura de ejemplo (DI): http://localhost:8080/api/invoices

## Evaluaciones del skill

El skill se probó con 3 casos (API de productos, entidad Customer con JPA y monolito Thymeleaf de tareas),
comparando ejecuciones con y sin skill:

| Iteración | Con skill | Sin skill | Tiempo con skill |
|---|---|---|---|
| 1 | 100% | 55% | 133 s |
| 2 (con correcciones) | 100% | 52% | 92 s |

Los casos están en `.claude/skills/spring-boot-best-practices/evals/` (solo en la copia local; están en
`.gitignore`). Con Claude Code se pueden
volver a correr desde la carpeta del skill:

```powershell
claude plugin eval . --allow-tools Write,Edit,Bash --scaffold
```

## Historial de cambios

### 2026-12-07

- Se creó el skill `spring-boot-best-practices` y se registró en `CLAUDE.md`.
- JPA y PostgreSQL pasan a ser dependencias bajo demanda, no por defecto.
- Correcciones tras la iteración 1: rutas largas en Windows en `init_project.py`, `@Transactional`
  solo con JPA, y `GlobalExceptionHandler` limitado a `@RestController`.
- Los recursos con password usan un record de registro en el `POST`.
- Se creó este README.
- Se agregó `.gitignore`: excluye workspaces/resultados de evaluaciones, `target/`, configuración local de
  Claude Code, variables de entorno, credenciales y archivos de IDE.
- Los casos de prueba (`evals/`) de los skills también quedan fuera del repositorio.
- Se generó el proyecto Spring Boot con el skill: Boot 4.2.0, Java 25, package
  `com.alexis.course.claude.springboot.springdi.app`, dependencias base (web, validation,
  springdoc-openapi, devtools, actuator), Maven Wrapper y packages de capas vacíos. Sin JPA/PostgreSQL.
- `CLAUDE.md` y este README documentan la estructura del proyecto.
- Se agregaron los componentes `Customer` e `Invoice` (`models/`), ambos `@Component`. `Customer` se
  inyecta en `Invoice` por atributo (`@Autowired` en el campo), a propósito para el ejemplo de DI; sus
  datos se leen de `application.properties` (`customer.*`, `invoice.description`). Test:
  `InvoiceInjectionTests`.
- Se agregó `InvoiceController` (`GET /api/invoices`) siguiendo las capas: `InvoiceService` +
  `InvoiceServiceImpl`, `InvoiceMapper` y los records `InvoiceDto` / `CustomerDto`. Test:
  `InvoiceControllerTests`.
- `application.properties` se lee en ISO-8859-1: los acentos se escriben como escapes Unicode
  (`P\u00e9rez`), si no Spring los lee mal (`PÃ©rez`).
- Se actualizó la estructura del proyecto en `CLAUDE.md` y en este README con las clases actuales.
- `Invoice` pasó a recibir `Customer` por constructor (antes por atributo).
- Se agregaron los items de la factura: `Product` (nombre, precio `BigDecimal`, `createAt`, `updateAt`)
  e `Item` (producto + cantidad, con su importe). La lista se registra como bean en `config/AppConfig`
  y se inyecta en `Invoice` por constructor; `Invoice.getTotal()` suma los importes.
  `GET /api/invoices` ahora devuelve `items` y `total`; `ProductDto` no expone `createAt`/`updateAt`.
- Se agregó una segunda lista de items, de supermercado (`itemsInvoiceSupermarket`: leche, pan, arroz,
  manzanas y huevos; total 24.40). Al haber dos beans `List<Item>`, `Invoice` elige la de oficina con
  `@Qualifier("itemsInvoice")`.
- Se agregó `src/main/resources/json/items.json` con 8 items (producto con nombre y precio, y cantidad).
  `AppConfig` lo lee con el `JsonMapper` de Spring Boot como bean `itemsInvoiceJson`, y `Invoice` pasa a
  usar esa lista (`@Qualifier("itemsInvoiceJson")`); el total de la factura es 2047.79. Para cambiar los
  items basta editar el JSON.
- Se creó el calificador propio `@PurchaseLines` (`qualifiers/`), una anotación meta-anotada con
  `@Qualifier`. Marca el bean `itemsInvoiceJson` y el parámetro del constructor de `Invoice`, en lugar de
  `@Qualifier("itemsInvoiceJson")`. Para cambiar la lista de la factura se mueve `@PurchaseLines` a otro
  `@Bean` de `AppConfig`.
- Se agregó `src/main/resources/csv/items.csv` con 10 items de papelería (`name,price,quantity`, UTF-8,
  con cabecera; total 72.40). `AppConfig` lo lee como bean `itemsInvoiceCsv` con un parser simple que
  indica la línea si una fila está mal formada. La factura sigue usando la lista JSON; para usar la del
  CSV se mueve `@PurchaseLines` a `itemsInvoiceCsv`.
