# Gestión de Deportes – Jakarta EE

Aplicación web desarrollada en **Java / Jakarta EE** para la gestión de deportes, países y equipos, implementando un **CRUD completo con relaciones entre entidades** y persistencia en **MySQL**.

El proyecto está orientado a la práctica de desarrollo backend, modelado relacional y arquitectura web clásica con Java.

---

## Capturas de la aplicación

### Listado de equipos
![Listado de equipos](screenshots/01_listado_equipos.png)

### Edición de equipo
![Editar equipo](screenshots/02_editar_equipo.png)


## Funcionalidades

- Gestión de equipos deportivos (alta, baja, modificación y consulta)
- Asociación de equipos con:
  - Deporte
  - País
- Persistencia de datos en base de datos relacional
- Navegación web mediante formularios y vistas

---

## Arquitectura

El proyecto sigue una estructura clásica por capas:

- **Capa de presentación**: Servlets / JSP
- **Capa de lógica**: Controladores y validaciones
- **Capa de persistencia**: Acceso a datos mediante JDBC
- **Base de datos**: MySQL con claves foráneas

---

## Modelo de datos

La base de datos está compuesta por las siguientes entidades:

- `deportes`
- `paises`
- `equipos`

Relaciones:
- Un equipo pertenece a un deporte
- Un equipo pertenece a un país

Las relaciones están implementadas mediante **claves foráneas**, garantizando integridad referencial.

---

## Seguridad y validaciones

- Uso de `PreparedStatement` para prevenir SQL Injection
- Validaciones básicas de datos de entrada
- Restricción de operaciones sensibles mediante control de flujo en el backend

> La aplicación no implementa autenticación avanzada, ya que el objetivo principal es el aprendizaje y la práctica de backend con Jakarta EE.

---

## Tecnologías utilizadas

- Java
- Jakarta EE (Servlets, JSP)
- MySQL
- JDBC
- Maven
- Apache Tomcat (o servidor compatible)
- HTML / CSS

---

## Ejecución del proyecto

1. Crear la base de datos ejecutando el script SQL incluido en `/database`
2. Configurar las credenciales de base de datos
3. Desplegar el proyecto en un servidor compatible con Jakarta EE
4. Acceder a la aplicación desde el navegador

---

## Objetivo del proyecto

Proyecto desarrollado con fines formativos para reforzar:

- Desarrollo backend con Java
- Modelado relacional
- Buenas prácticas básicas de seguridad
- Arquitectura web clásica

---

## Posibles mejoras futuras

- Migración completa a JPA / Hibernate
- Implementación de autenticación y roles
- Paginación de resultados
- Validaciones con Bean Validation
- Dockerización del entorno

---

## Autor

Proyecto desarrollado por **David Altamirano**  
