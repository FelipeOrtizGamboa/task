# Backend – Planificador de Tareas (Spring Boot + PostgreSQL)

API REST en `http://localhost:8080/api/tasks`.

## Archivos de este paquete
Copia `src/main/java/com/planificador/tasks/*` y `src/main/resources/application.properties`
dentro de un proyecto generado con Spring Initializr (Maven, group `com.planificador`,
artifact `tasks`, dependencias: Spring Web, Spring Data JPA, PostgreSQL Driver, Validation).

## Ejecutar
```bash
# Windows (PowerShell):  $env:DB_PASSWORD="tu_clave"
# Linux/Mac:             export DB_PASSWORD="tu_clave"
./mvnw spring-boot:run
```

## Endpoints
| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | /api/tasks | Lista todas las tareas |
| POST | /api/tasks | Crea una tarea (201) |
| PUT | /api/tasks/{id} | Actualiza una tarea |
| DELETE | /api/tasks/{id} | Elimina una tarea (204) |

Cuerpo JSON de ejemplo:
```json
{ "name": "Estudiar JPA", "description": "Capítulo 3", "dueDate": "2026-12-20", "status": "PENDING" }
```
Estados válidos: `PENDING`, `IN_PROGRESS`, `DONE`.
