
# Pruebas v1.1 – Lista de espera de reservas

Issue: #3 · Milestone: v1.1

## Casos de prueba

| ID | Acción | Resultado esperado |
|---|---|---|
| R01 | Reservar un libro disponible | Rechazado |
| R02 | Reservar un libro prestado | Reserva registrada |
| R03 | Reservar dos veces con el mismo socio | Rechazado |
| R04 | El prestatario reserva su propio libro | Rechazado |
| R05 | Ver lista de espera con dos reservas | Aparecen en orden de llegada |
| R06 | Devolver un libro con reservas | Se presta al primero de la lista y se avisa |
| R07 | Ver la lista tras la devolución | Solo queda el segundo socio |
| R08 | Reservar un ID inexistente | Rechazado |



## Resultados

| ID | Resultado obtenido | Estado |
|---|---|---|
| R01 | Rechazado | PASS |
| R02 | Reserva registrada | PASS |
| R03 | Rechazado | PASS |
| R04 | Rechazado | PASS |
| R05 | Luis, Marta | PASS |
| R06 | Prestado a Luis | PASS |
| R07 | Marta | PASS |
| R08 | Rechazado | PASS |

## Evidencias
Ejecución de `java -cp out BibliotecaTest`: 18 pruebas superadas (10 iniciales + 8 de reservas).