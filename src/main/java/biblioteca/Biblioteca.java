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
    /** Número máximo de libros que un socio puede tener prestados a la vez. */
    public static final int MAX_PRESTAMOS = 3;

    private final Map<Integer, Libro> libros = new LinkedHashMap<>();
    private final Map<Integer, Deque<String>> reservas = new HashMap<>();
    private final Map<Integer, Integer> vecesPrestado = new HashMap<>();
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
        String nombre = validar(persona);
        if (libro == null || !libro.disponible()) return false;
        if (!puedePedirPrestado(nombre)) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), nombre));
        vecesPrestado.merge(id, 1, Integer::sum);
        return true;
    }

    /** Número de libros que tiene prestados ahora mismo un socio. */
    public int prestamosDe(String persona) {
        String nombre = validar(persona);
        int total = 0;
        for (Libro libro : libros.values()) {
            if (!libro.disponible() && libro.prestatario().equalsIgnoreCase(nombre)) total++;
        }
        return total;
    }

    /** Indica si el socio todavía no ha llegado al límite de préstamos. */
    public boolean puedePedirPrestado(String persona) {
        return prestamosDe(persona) < MAX_PRESTAMOS;
    }

    /**
     * Devuelve un libro. Si tiene reservas, se presta automáticamente
     * al primer socio de la lista de espera que no haya llegado al límite.
     */
    public boolean devolver(int id) {
        Libro libro = libros.get(id);
        if (libro == null || libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), null));
        Deque<String> cola = reservas.get(id);
        if (cola != null) {
            for (String socio : new ArrayList<>(cola)) {
                if (puedePedirPrestado(socio)) {
                    cola.remove(socio);
                    libros.put(id, new Libro(id, libro.titulo(), libro.autor(), socio));
                    vecesPrestado.merge(id, 1, Integer::sum);
                    break;
                }
            }
        }
        return true;
    }

    public boolean eliminar(int id) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.remove(id);
        reservas.remove(id);
        vecesPrestado.remove(id);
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

    /** Número de libros disponibles en el catálogo. */
    public int totalDisponibles() {
        int total = 0;
        for (Libro libro : libros.values()) {
            if (libro.disponible()) total++;
        }
        return total;
    }

    /** Número de libros prestados ahora mismo. */
    public int totalPrestados() {
        return libros.size() - totalDisponibles();
    }

    /** Veces que se ha prestado un libro desde que arrancó el programa. */
    public int vecesPrestado(int id) {
        return vecesPrestado.getOrDefault(id, 0);
    }

    /** Los n libros más prestados (solo los que se han prestado alguna vez), de más a menos. */
    public List<Libro> masPrestados(int n) {
        List<Libro> ranking = new ArrayList<>();
        for (Libro libro : libros.values()) {
            if (vecesPrestado(libro.id()) > 0) ranking.add(libro);
        }
        ranking.sort((a, b) -> vecesPrestado(b.id()) - vecesPrestado(a.id()));
        return ranking.subList(0, Math.min(n, ranking.size()));
    }

    private static String validar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío.");
        }
        return texto.strip();
    }
}