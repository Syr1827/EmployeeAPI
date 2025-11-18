### Employee API - Microservicio REST
Microservicio REST desarrollado con Spring Boot 3.5.7 y Java 21 para la gestión de empleados de una empresa.

#### Características
- API REST completa para CRUD de empleados
- Gestión de empleados con estado activo/inactivo
- Validación de datos de entrada
- Documentación automática con Swagger/OpenAPI
- Manejo global de excepciones
- Arquitectura en capas (Controller, Service, Repository)
- Patrón de diseño orientado a interfaces
- Datos en memoria (hardcodeados)

#### Instalación y Ejecución
- Pre-requisitos
    - Java 21 o superior
    - Maven 3.6+ (opcional, el proyecto incluye Maven Wrapper)

- Pasos previos
    - Clonar el repositorio
  
     git clone https://github.com/Syr1827/EmployeeAPI.git

- Ejecutar la Aplicación
    - Windows (CMD):
    
    mvnw.cmd spring-boot:run

    - Windows (PowerShell):
    
    .\mvnw.cmd spring-boot:run

    - Linux/Mac:
    
    ./mvnw spring-boot:run

#### Una vez realizado estos pasos, la aplicación estará disponible en: http://127.0.0.1:8080 o http://localhost:8080

#### Documentación de la API
Una vez ejecutada la aplicación, accede a:

- Swagger UI: http://localhost:8080/swagger-ui.html

- OpenAPI JSON: http://localhost:8080/v3/api-docs

#### Datos Iniciales
Los datos están hardcodeados en EmployeeRepositoryImpl con 5 empleados de ejemplo:

Juan Pérez - Desarrollador - $50,000

María García - Gerente de Proyecto - $75,000

Carlos López - Analista de Sistemas - $60,000

Jessica Rodrigez - Auxiliar de Talento Humano - $45,000

Roberto Machado - Desarrollador - $59,000

##### Nota: Los datos se almacenan en memoria y se pierden al reiniciar la aplicación.