public class Libro {
    private String nombre;
    private String autor;
    private Genero genero;
    private boolean prestado;

    public Libro(String nombre, String autor, Genero genero) {
        this.nombre = nombre;
        this.autor = autor;
        this.genero = genero;
        this.prestado = false;
    }
    public String getNombre() {
        return nombre;
    }
    public String getAutor() {
        return autor;
    }
    public Genero getGenero() {
        return genero;
    }
    public boolean estaPrestado() {
        return prestado;
    }
    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }
    @Override
    public String toString() {
        return "Libro: " + nombre + " | Autor: " + autor + " | Género: " + genero + 
               (prestado ? " (Prestado)" : " (Disponible)");
    }
}