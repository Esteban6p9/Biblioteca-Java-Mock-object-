import java.util.ArrayList;
public class GestorBiblioteca {
    public ArrayList<Libro> libros;
    public ArrayList<Usuario> usuarios;
    public ArrayList<Prestamo> prestamos;
    public GestorBiblioteca() {
        libros = new ArrayList<>();
        usuarios = new ArrayList<>();
        prestamos = new ArrayList<>();
    }
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }
    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }
    public void mostrarLibros() {
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }
        for (int i = 0; i < libros.size(); i++) {
            System.out.println(i + ". " + libros.get(i));
        }
    }
    public void mostrarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
            return;
        } 
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println(i + ". " + usuarios.get(i));
        }
    }
    public boolean mostrarPrestamos() {
        if (prestamos.isEmpty()) {
            System.out.println("No hay préstamos activos.");
            return false;
        }
        for (int i = 0; i < prestamos.size(); i++) {
            System.out.println(i + ". " + prestamos.get(i));
        }
        return true;
    }
    public void prestarLibro(int idUsuario, int idLibro) {
        if (!validarIndices(idUsuario, idLibro)) {
            return;
        }
        Usuario usuario = usuarios.get(idUsuario);
        Libro libro = libros.get(idLibro);
        if (libro.estaPrestado()) {
            System.out.println("Este libro ya está prestado.");
            return;
        }
        if (usuario.getLibrosPrestados() >= 3) {
            System.out.println("El usuario ya tiene el máximo de libros permitidos (3).");
            return;
        }
        libro.setPrestado(true);
        usuario.prestarLibro();
        prestamos.add(new Prestamo(usuario, libro));
        System.out.println("Préstamo realizado con éxito.");
    }
    private Prestamo obtenerPrestamo(int idPrestamo) {
        if (idPrestamo < 0 || idPrestamo >= prestamos.size()) {
            return null;
        }
        return prestamos.get(idPrestamo);
    }
    private boolean validarIndices(int idUsuario, int idLibro) {
        if(idUsuario < 0 || idUsuario >= usuarios.size()) {
            System.out.println("ID de usuario no válido.");
            return false;
        }
        if (idLibro < 0 || idLibro >= libros.size()) {
            System.out.println("ID de libro no válido.");
            return false;
        }
        return true;
    }
    public void devolverLibro(int idPrestamo){
        if(idPrestamo < 0 || idPrestamo >= prestamos.size()){
            System.out.println("ID del préstamo no válido.");
            return;
        }
        Prestamo prestamo = prestamos.get(idPrestamo);
        prestamo.getLibro().setPrestado(false);
        prestamo.getUsuario().devolverLibro();
        prestamos.remove(idPrestamo);
        System.out.println("Libro devuelto con éxito.");
    }
}