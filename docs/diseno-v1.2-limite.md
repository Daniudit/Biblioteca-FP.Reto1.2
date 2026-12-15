# Diseño v1.2 – Límite de préstamos por socio

Issue: #4 · Milestone: v1.2

## Objetivo
Evitar que un socio acapare libros: cada socio puede tener como máximo 3 libros prestados a la vez.

## Requisitos
- Constante MAX_PRESTAMOS = 3 en Biblioteca.
- Al prestar, si el socio ya tiene 3 libros, el préstamo se rechaza con un mensaje claro.
- Los nombres se comparan sin distinguir mayúsculas (Ana = ana).
- Nueva opción 8 en el menú: ver cuántos préstamos tiene un socio.
- Al devolver un libro con reservas, se presta al primer socio de la lista que no esté en el límite.

## Archivos afectados
- src/main/java/biblioteca/Biblioteca.java
- src/main/java/biblioteca/Main.java
- README.md