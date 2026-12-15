# Pruebas de Biblioteca-FP

Ejecutar las pruebas automatizadas indicadas en el README principal. No requieren dependencias adicionales.

## Casos manuales iniciales

| ID | Acción | Resultado esperado |
|---|---|---|
| T01 | Arrancar y listar | Dos libros disponibles de ejemplo. |
| T02 | Añadir libro con título y autor | Nuevo libro con ID único. |
| T03 | Prestar libro disponible | Figura el nombre del prestatario. |
| T04 | Intentar volver a prestar ese libro | Operación rechazada. |
| T05 | Intentar eliminar libro prestado | Operación rechazada. |
| T06 | Devolver libro | Disponible de nuevo. |
| T07 | Eliminar libro disponible | Desaparece del catálogo. |
| T08 | Introducir ID inexistente o texto en lugar del ID | Mensaje de error; el programa continúa. |
| T09 | Introducir título vacío | Alta rechazada. |
| T10 | Salir y reiniciar | Se restaura el catálogo inicial (no hay persistencia). |

Para cada nueva Milestone, añadir casos de prueba y registrar resultados esperados, obtenidos y PASS/FAIL.
# Biblioteca-FP v1.2 — Reto 1.2.

| Opción | Acción |
|---|---|
| 1 | Listar libros, ID, título, autor, estado y reservas en espera. |
| 2 | Añadir un libro con título y autor. |
| 3 | Prestar un libro disponible indicando ID y prestatario (máximo 3 libros por socio). |
| 4 | Devolver un libro prestado indicando ID. Si tiene reservas, se presta al primero de la lista. |
| 5 | Eliminar un libro disponible por ID. |
| 6 | Reservar un libro prestado (lista de espera). |
| 7 | Ver la lista de espera de un libro. |
| 8 | Ver cuántos libros tiene prestados un socio. |
| 0 | Salir. |