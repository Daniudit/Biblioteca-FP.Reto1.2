package biblioteca;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Lógica de negocio del catálogo, los préstamos y las reservas. */
public class Biblioteca {
    private final Map<Integer, Libro> libros = new LinkedHashMap<>();
    private final Map<Integer, Deque<String>> reservas = new HashMap<>();
    private int siguienteId = 1;

    public Libro agregar(String titulo, String autor) {
        Libro libro = new Libro(siguienteId, validar(titulo), validar(autor), null);
        libros.put(siguienteId++, libro);
        return libro;
    }

    public List<Libro> listar() {
        return new ArrayList<>(libros.values());
    }

    public boolean prestar(int id, String persona) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), validar(persona)));
        return true;
    }

    /**
     * Devuelve un libro. Si tiene reservas, se presta automáticamente
     * al primer socio de la lista de espera.
     */
    public boolean devolver(int id) {
        Libro libro = libros.get(id);
        if (libro == null || libro.disponible()) return false;
        Deque<String> cola = reservas.get(id);
        String siguiente = (cola == null) ? null : cola.pollFirst();
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), siguiente));
        return true;
    }

    public boolean eliminar(int id) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.remove(id);
        reservas.remove(id);
        return true;
    }

    /**
     * Añade un socio a la lista de espera de un libro prestado.
     * Se rechaza si el libro no existe, está disponible, el socio ya lo tiene
     * prestado o ya está en la lista.
     */
    public boolean reservar(int id, String persona) {
        Libro libro = libros.get(id);
        String nombre = validar(persona);
        if (libro == null || libro.disponible()) return false;
        if (libro.prestatario().equalsIgnoreCase(nombre)) return false;
        Deque<String> cola = reservas.computeIfAbsent(id, k -> new ArrayDeque<>());
        for (String socio : cola) {
            if (socio.equalsIgnoreCase(nombre)) return false;
        }
        cola.addLast(nombre);
        return true;
    }

    /** Lista de espera de un libro, en orden de llegada. */
    public List<String> reservasDe(int id) {
        Deque<String> cola = reservas.get(id);
        return (cola == null) ? new ArrayList<>() : new ArrayList<>(cola);
    }

    private static String validar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío.");
        }
        return texto.strip();
    }
}