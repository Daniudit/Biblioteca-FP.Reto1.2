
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