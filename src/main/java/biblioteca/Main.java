package biblioteca;

import java.util.Scanner;

/** Interfaz de consola. */
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.agregar("Don Quijote de la Mancha", "Miguel de Cervantes");
        biblioteca.agregar("La metamorfosis", "Franz Kafka");
        try (Scanner entrada = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Biblioteca-FP v1.3 ===");
                System.out.println("1. Listar libros\n2. Añadir libro\n3. Prestar libro\n4. Devolver libro\n5. Eliminar libro\n6. Reservar libro prestado\n7. Ver lista de espera\n8. Ver préstamos de un socio\n9. Ver estadísticas\n0. Salir");
                System.out.print("Opción: ");
                if (!entrada.hasNextLine()) return;
                String opcion = entrada.nextLine().strip();
                try {
                    switch (opcion) {
                        case "1" -> {
                            if (biblioteca.listar().isEmpty()) System.out.println("Catálogo vacío.");
                            for (Libro libro : biblioteca.listar()) {
                                String estado = libro.disponible() ? "Disponible" : "Prestado a " + libro.prestatario();
                                int enEspera = biblioteca.reservasDe(libro.id()).size();
                                if (enEspera > 0) estado += " (" + enEspera + " en espera)";
                                System.out.printf("%d | %s | %s | %s%n", libro.id(), libro.titulo(), libro.autor(), estado);
                            }
                        }
                        case "2" -> {
                            String titulo = leer(entrada, "Título: ");
                            String autor = leer(entrada, "Autor: ");
                            Libro libro = biblioteca.agregar(titulo, autor);
                            System.out.println("Libro añadido. ID: " + libro.id());
                        }
                        case "3" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            String persona = leer(entrada, "Nombre del prestatario: ");
                            if (biblioteca.prestar(id, persona)) {
                                System.out.println("Préstamo registrado.");
                            } else if (!biblioteca.puedePedirPrestado(persona)) {
                                System.out.println("El socio ya tiene " + Biblioteca.MAX_PRESTAMOS + " libros prestados. Debe devolver alguno.");
                            } else {
                                System.out.println("Libro inexistente o no disponible.");
                            }
                        }
                        case "4" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            if (biblioteca.devolver(id)) {
                                System.out.println("Devolución registrada.");
                                Libro libro = biblioteca.listar().stream().filter(l -> l.id() == id).findFirst().orElseThrow();
                                if (!libro.disponible()) {
                                    System.out.println("Aviso: el libro tenía reserva y se ha prestado a " + libro.prestatario() + ".");
                                }
                            } else {
                                System.out.println("Libro inexistente o no prestado.");
                            }
                        }
                        case "5" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            System.out.println(biblioteca.eliminar(id) ? "Libro eliminado." : "Libro inexistente o prestado.");
                        }
                        case "6" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            String persona = leer(entrada, "Nombre del socio: ");
                            System.out.println(biblioteca.reservar(id, persona)
                                    ? "Reserva registrada. Posición en la lista: " + biblioteca.reservasDe(id).size()
                                    : "No se puede reservar: libro inexistente, disponible o socio ya en la lista.");
                        }
                        case "7" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            var lista = biblioteca.reservasDe(id);
                            if (lista.isEmpty()) System.out.println("No hay reservas para ese libro.");
                            for (int i = 0; i < lista.size(); i++) System.out.println((i + 1) + ". " + lista.get(i));
                        }
                        case "8" -> {
                            String persona = leer(entrada, "Nombre del socio: ");
                            System.out.println(persona.strip() + " tiene " + biblioteca.prestamosDe(persona)
                                    + " de " + Biblioteca.MAX_PRESTAMOS + " préstamos permitidos.");
                        }
                        case "9" -> {
                            System.out.println("Libros en el catálogo: " + biblioteca.listar().size());
                            System.out.println("Disponibles: " + biblioteca.totalDisponibles());
                            System.out.println("Prestados: " + biblioteca.totalPrestados());
                            System.out.println("Top 3 más prestados:");
                            var top = biblioteca.masPrestados(3);
                            if (top.isEmpty()) System.out.println("  Todavía no se ha prestado ningún libro.");
                            for (int i = 0; i < top.size(); i++) {
                                Libro libro = top.get(i);
                                System.out.printf("  %d. %s (%d veces)%n", i + 1, libro.titulo(), biblioteca.vecesPrestado(libro.id()));
                            }
                        }
                        case "0" -> { System.out.println("Hasta pronto."); return; }
                        default -> System.out.println("Opción no válida.");
                    }
                } catch (IllegalArgumentException ex) {
                    System.out.println("Entrada no válida: " + ex.getMessage());
                } catch (java.util.NoSuchElementException ex) {
                    return;
                }
            }
        }
    }

    private static String leer(Scanner entrada, String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine();
    }
}