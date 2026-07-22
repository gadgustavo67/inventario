# Inventario (Spring Boot + PostgreSQL)

Aplicacion web con pantalla de inicio de sesion. Tras autenticarse, el super usuario
puede administrar **categorias** y **productos**. Toda la estructura de la base de datos
se genera automaticamente a partir de las **entidades JPA** (Hibernate `ddl-auto=update`).

## Tecnologias

- Java 21
- Spring Boot 3.3 (Web, Data JPA, Security, Thymeleaf, Validation)
- PostgreSQL (base de datos `test-db`)
- Docker / Docker Compose

## Credenciales del super usuario

| Usuario  | Contrasena  |
|----------|-------------|
| gustavo  | mangosson   |

El usuario se crea automaticamente al iniciar la aplicacion (ver `DataInitializer`).

## Opcion A: Todo con Docker (recomendado)

Levanta PostgreSQL y la aplicacion:

```bash
docker compose up --build -d
```

Los datos de PostgreSQL se guardan en `../db` (`/proyectos/db`), asi que
persisten aunque reinicies o vuelvas a crear los contenedores.

Luego abre: http://localhost:8088

Para ver logs:

```bash
docker compose logs -f app
```

Para detener:

```bash
docker compose down
```

## Opcion B: Solo base de datos en Docker

### Requisitos

- **JDK 21 completo** (con `javac`, no solo JRE). Verifica con `javac -version`.
  Si en tu equipo solo hay JRE, exporta `JAVA_HOME` a un JDK 21, por ejemplo:

  ```bash
  export JAVA_HOME=/home/gustavo/.tools/jdk-21.0.11+10
  export PATH="$JAVA_HOME/bin:$PATH"
  ```

> No necesitas instalar Maven: el proyecto incluye el wrapper `./mvnw`.

### 1. Levantar PostgreSQL

```bash
docker compose up -d postgres
```

Esto crea la base de datos `test-db` con usuario/contrasena `postgres` / `postgres`
en el puerto `5432`.

Si usas tu propio PostgreSQL, crea la base de datos y ajusta las credenciales:

```sql
CREATE DATABASE "test-db";
```

### 2. Ejecutar la aplicacion

```bash
./mvnw spring-boot:run
```

Luego abre: http://localhost:8088

Seras redirigido a la pantalla de login. Ingresa con `gustavo` / `mangosson`.

## Uso

- **Categorias**: crea, edita y elimina categorias.
- **Productos**: crea productos asignandoles una categoria, con precio y stock.

## Estructura

```
src/main/java/com/gustavo/inventario/
  model/        -> Entidades JPA (Usuario, Categoria, Producto, Rol)
  repository/   -> Repositorios Spring Data JPA
  service/      -> Logica de negocio y UserDetailsService
  controller/   -> Controladores MVC (login, productos, categorias)
  config/       -> Seguridad, seed de datos y conversores
src/main/resources/
  templates/    -> Vistas Thymeleaf
  static/css/   -> Estilos
  application.properties
Dockerfile
docker-compose.yml
```

## Compilar

```bash
./mvnw clean package
```
