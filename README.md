Este proyecto es una API backend que permite gestionar registros de contenido mediante operaciones CRUD. Fue desarrollado como práctica de desarrollo backend utilizando Java, Spring Boot, Maven, SQL y arquitectura por capas.

El objetivo del proyecto es aplicar conceptos fundamentales de desarrollo backend, creación de endpoints REST, conexión con base de datos relacional, consultas SQL y buenas prácticas de organización de código.

## Tecnologías utilizadas

- Java
- Spring Boot
- Maven
- SQL
- Spring Data JDBC
- Postman
- Git
- GitHub

## Funcionalidades

- Crear contenido
- Consultar todos los registros
- Consultar contenido por ID
- Actualizar contenido
- Eliminar contenido
- Buscar contenido por palabra clave
- Filtrar contenido por estado

## Estructura del proyecto

El proyecto está organizado por capas:


### Capas principales

- `controller`: contiene los endpoints REST de la aplicación.
- `model`: contiene las clases principales del dominio.
- `repository`: contiene la interfaz de acceso a datos.
- `ContentCalendarApplication`: clase principal de arranque del proyecto Spring Boot.

## Endpoints principales

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/content` | Obtiene todos los contenidos |
| GET | `/api/content/{id}` | Obtiene un contenido por ID |
| POST | `/api/content` | Crea un nuevo contenido |
| PUT | `/api/content/{id}` | Actualiza un contenido existente |
| DELETE | `/api/content/{id}` | Elimina un contenido |
| GET | `/api/content/search/{keyword}` | Busca contenido por palabra clave |
| GET | `/api/content/status/{status}` | Filtra contenido por estado |


## Modelo de contenido

El modelo principal del proyecto representa un contenido con información como:

- ID
- Título
- Descripción
- Estado
- Tipo de contenido
- Fecha de creación
- Fecha de actualización
- URL

## Cómo ejecutar el proyecto

### 1. Clonar el repositorio

```bash
git clone https://github.com/Pndaneitor/content-calendar-api.git
```

### 2. Entrar a la carpeta del proyecto
```bash
cd content-calendar-api
```

### 3. Ejecutar la aplicación desde un IDE, como IntelliJ IDEA

Ejemplo de petición `POST`:

```json
{
  "title": "Mi primer contenido",
  "description": "Contenido de prueba para la API",
  "status": "IDEA",
  "contentType": "ARTICLE",
  "url": "https://example.com"
}
```

### 4.- Base de datos

El proyecto utiliza una base de datos en memoria H2.

La consola de H2 puede abrirse desde el navegador en:

```txt
http://localhost:8081/h2-console
```

Datos de conexión:

```txt
JDBC URL: jdbc:h2:mem:content
User Name: sa
Password: 
```

El campo de contraseña debe dejarse vacío.

## Aprendizajes aplicados

En este proyecto se aplicaron conceptos como:

- Desarrollo de APIs REST
- Uso de Java con Spring Boot
- Organización por capas
- Uso de repositorios con Spring Data JDBC
- Manejo de métodos HTTP
- Pruebas de endpoints con Postman
- Control de versiones con Git y GitHub

## Estado del proyecto

Proyecto desarrollado con fines de aprendizaje y portafolio profesional.
