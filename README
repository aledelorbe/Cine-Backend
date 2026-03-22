# Cine (Backend)

El proyecto **Cine** es una aplicación backend desarrollada con **Spring Boot**, **H2** y **Kotlin**. Su objetivo es gestionar actores con información como nombre y edad, proporcionando una API REST para realizar operaciones CRUD (Crear, Leer, Actualizar y Eliminar) sobre estos registros almacenadas en una base de datos H2.

## Tecnologías Utilizadas

- **Spring Boot**: Framework para construir aplicaciones Java. Particularmente en este proyecto se utiliza la versión `3.5.3`.
  - **Jakarta Validation**: Validación de datos de entrada.
- **Kotlin**: Lenguaje de programación principal. Para este proyecto en específico se utilizó la versión `1.9.25`.
- **Java**: Lenguaje de programación secundario. Para este proyecto en específico se utilizó el `JDK 17`.
- **Maven**: Para la gestión de dependencias y construcción del proyecto.
- **H2**: Base de datos SQL en memoria usado para almacenar los registros.
- **Postman**: Para simular ser un cliente que hace peticiones al servidor y probar los endpoints.

## Características

### EndPoint's

Rutas organizadas para interactuar con los actores. Operaciones soportadas:

- Listar todas las actores.
- Obtener un actor específico por su ID.
- Crear nuevos actores. Para ello se debe ingresar el nombre y la edad de una actor.
- Actualizar actores existentes.
- Eliminar actores individuales.

### Gestor de base de datos

- Integración con H2 para la manipulación de datos.
- La base de datos SQL cuenta con una sola tabla, la cual gestiona la información de los actores.

### Validaciones

Se emplean las siguientes validaciones:

- No se permite que el atributo **nombre** del actor se reciba con un valor vacío o con puros espacios en blanco.
- No se permite que el atributo **edad** se reciba con un valor menor o igual a cero.

### Patrones de diseño

- Se emplea el patrón de diseño arquitectónico conocido como **MVC**, para separar en diferentes capas el código del proyecto.

## Estructura del Proyecto

### Código fuente de la aplicación

- `controllers/`: Carpeta donde se almacenan las clases que manejan las solicitudes HTTP y definen los endpoints de la API.
- `services/`: Carpeta donde se almacenan las clases que contienen el código relacionado con la lógica de negocio.
- `repositories/`: Carpeta donde se almacenan las interfaces que extienden de una interfaz que permite el manejo de datos.
- `entities/`: Carpeta donde se almacenan las clases que se mapean con sus respectivas colecciones en la base de datos.

## Demo

Puedes ver una demo del proyecto en el siguiente enlace: [Cine](url_inventada).

## Futuras mejoras

- Implementar la entidad pelicula y crear la relacion muchos a muchos con la entidad actor.
- Crear el swagger de este proyecto.
- Implementar las pruebas unitarias con Junit y mockito
- Implementar las pruebas de integracion.
- Dockerizar el proyecto.
- Quizas dividir la app en dos microservicios: uno para la gestion de actores y otro para la gestion de peliculas.
- Actualizar el readme.
- Despliegue en aws.
- Despliegue automatico usando jenkins.

----

# Cine (Backend)

The **Cine** project is a backend application developed with **Spring Boot**, **H2**, and **Kotlin**. Its main goal is to manage actors with information such as name and age, providing a REST API to perform CRUD operations (Create, Read, Update, and Delete) on these records stored in an H2 database.

## Technologies Used

- **Spring Boot**: Framework for building Java applications. This project uses version `3.5.3`.
  - **Jakarta Validation**: Used for input data validation.
- **Kotlin**: Main programming language. This project uses version `1.9.25`.
- **Java**: Secondary programming language. This project uses `JDK 17`.
- **Maven**: Dependency management and project build tool.
- **H2**: In-memory SQL database used to store records.
- **Postman**: Used to simulate a client making requests to the server and to test endpoints.

## Features

### Endpoints

Organized routes to interact with actors. Supported operations:

- Retrieve all actors.
- Get a specific actor by ID.
- Create new actors by providing name and age.
- Update existing actors.
- Delete individual actors.

### Database Management

- Integration with H2 for data manipulation.
- The SQL database contains a single table that manages actor information.

### Validations

The following validations are applied:

- The **name** attribute of an actor cannot be empty or contain only whitespace.
- The **age** attribute must be greater than zero.

### Design Patterns

- The **MVC (Model-View-Controller)** architectural pattern is used to separate the application into different layers.

## Project Structure

### Application Source Code

- `controllers/`: Contains classes that handle HTTP requests and define API endpoints.
- `services/`: Contains classes related to business logic.
- `repositories/`: Contains interfaces that extend data access interfaces.
- `entities/`: Contains classes mapped to database tables.

## Demo

You can view a demo of the project at the following link: [Cine](url_inventada).

## Future Improvements

- Implement the movie entity and create a many-to-many relationship with the actor entity.
- Create Swagger documentation for the project.
- Implement unit tests using JUnit and Mockito.
- Implement integration tests.
- Dockerize the project.
- Possibly split the application into two microservices: one for actor management and another for movie management.
- Update the README.
- Deploy on AWS.
- Set up automatic deployment using Jenkins.
