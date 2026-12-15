import biblioteca.Biblioteca;
import biblioteca.Libro;

public class BibliotecaTest {
    private static int pruebas = 0;

    private static void comprobar(boolean condicion, String nombre) {
        if (!condicion) throw new AssertionError(nombre);
        pruebas++;
        System.out.println("PASS: " + nombre);
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        Libro a = b.agregar("Libro A", "Autor A");
        Libro c = b.agregar("Libro B", "Autor B");
        comprobar(a.id() != c.id() && b.listar().size() == 2, "Alta e identificadores únicos");
        comprobar(a.disponible(), "Disponibilidad inicial");
        comprobar(b.prestar(a.id(), "Ana") && !b.listar().get(0).disponible(), "Préstamo");
        comprobar(!b.prestar(a.id(), "Luis"), "Rechazar préstamo duplicado");
        comprobar(!b.eliminar(a.id()), "No eliminar un libro prestado");
        comprobar(b.devolver(a.id()) && b.listar().get(0).disponible(), "Devolución");
        comprobar(!b.devolver(a.id()), "Rechazar devolución duplicada");
        comprobar(b.eliminar(a.id()) && b.listar().size() == 1, "Eliminar libro disponible");
        comprobar(!b.prestar(999, "Ana") && !b.devolver(999) && !b.eliminar(999), "ID inexistente");
        boolean invalido = false;
        try { b.agregar(" ", "Autor"); } catch (IllegalArgumentException ex) { invalido = true; }
        comprobar(invalido && b.listar().size() == 1, "Validación de título vacío");
        // v1.1 - Lista de espera de reservas
        Biblioteca r = new Biblioteca();
        Libro libro = r.agregar("Libro R", "Autor R");
        comprobar(!r.reservar(libro.id(), "Luis"), "R01 No reservar un libro disponible");
        r.prestar(libro.id(), "Ana");
        comprobar(r.reservar(libro.id(), "Luis") && r.reservar(libro.id(), "Marta"), "R02 Reservar un libro prestado");
        comprobar(!r.reservar(libro.id(), "luis"), "R03 No repetir socio en la lista");
        comprobar(!r.reservar(libro.id(), "Ana"), "R04 El prestatario no puede reservar su libro");
        comprobar(r.reservasDe(libro.id()).equals(java.util.List.of("Luis", "Marta")), "R05 Orden de llegada");
        comprobar(r.devolver(libro.id()) && "Luis".equals(r.listar().get(0).prestatario()), "R06 Al devolver se presta al primero de la lista");
        comprobar(r.reservasDe(libro.id()).equals(java.util.List.of("Marta")), "R07 La lista avanza tras la devolución");
        comprobar(!r.reservar(999, "Ana"), "R08 No reservar un ID inexistente");

        System.out.println(pruebas + " pruebas superadas.");
    }
}