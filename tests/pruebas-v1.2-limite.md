# Pruebas v1.2 – Límite de préstamos por socio

Issue: #6 · Milestone: v1.2

## Casos de prueba

| ID | Acción | Resultado esperado |
|---|---|---|
| L01 | Consultar préstamos de un socio nuevo | 0 |
| L02 | Prestar 3 libros a Ana | Los 3 préstamos se registran |
| L03 | Consultar préstamos de Ana | 3 |
| L04 | Prestar un 4.º libro a Ana | Rechazado; el libro sigue disponible |
| L05 | Prestar ese libro a Luis | Préstamo registrado |
| L06 | Ana devuelve uno y pide otro (escrito “ana”) | Préstamo registrado |
| L07 | Devolver libro reservado por Ana (en el límite) y Marta | Pasa a Marta |

## Resultados

| ID | Resultado obtenido | Estado |
|---|---|---|
| L01 | 0 | PASS |
| L02 | 3 préstamos registrados | PASS |
| L03 | 3 | PASS |
| L04 | Rechazado | PASS |
| L05 | Préstamo registrado | PASS |
| L06 | Préstamo registrado | PASS |
| L07 | Prestado a Marta | PASS |

## Evidencias
Ejecución de `java -cp out BibliotecaTest`: 25 pruebas superadas (18 anteriores + 7 del límite).