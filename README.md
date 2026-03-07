# ForoHub API 🚀

Una API RESTful para un foro de discusión, construida con Java y Spring Boot. Este proyecto permite a los usuarios registrarse, autenticarse y gestionar tópicos de conversación.
Este proyecto es parte de la **formacion Back-End** del programa **Oracle Next Education**  gracias a Alura y Oracle.

## 🛠️ Tecnologías Utilizadas

* **Java** (Versión 25)
* **Spring Boot** (Versión 4.0.3)
* **Spring Security & JWT** para autenticación y autorización.
* **Spring Data JPA / Hibernate** para el mapeo objeto-relacional.
* **Base de datos:** (MySQL)
* **Flyway** para migraciones de base de datos.
* **Lombok** para reducir código boilerplate.

## ⚙️ Funcionalidades Principales

* **Autenticación Stateless:** Login de usuarios mediante generación y validación de tokens JWT.
* **Gestión de Tópicos (CRUD):** Creación, lectura, actualización y eliminación de tópicos.
* **Borrado Lógico:** Implementación de `@Aspect` (AOP) y filtros de Hibernate para ocultar registros sin eliminarlos de la base de datos.
* **Manejo Global de Errores:** Intercepción de excepciones (400, 404, 500) mediante `@RestControllerAdvice` para respuestas estandarizadas y seguras.
* **Arquitectura DDD:** Código estructurado por dominios (Tópico, Usuario) separando la lógica de negocio de la infraestructura.

## 🚀 Cómo ejecutar el proyecto

1.  Clonar el repositorio: `git clone https://github.com/leo-cordova/FORO-HUB`
2.  Configurar las variables de entorno en `application.properties` (credenciales de BD y secret del JWT).
3.  Ejecutar la aplicación usando Maven: `mvn spring-boot:run`
