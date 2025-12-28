public class Usuario {
    private String nombre;
    private String apellido;
    private String cedula;
    private int librosPrestados;

    public Usuario(String nombre, String apellido, String cedula) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.librosPrestados = 0;
    }
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
    public String getCedula() {
        return cedula;
    }
    public int getLibrosPrestados(){
        return librosPrestados;
    }
    public void prestarLibro() {
        librosPrestados++;
    }
    //mio
    public void devolverLibro() {
        if (librosPrestados > 0){
            librosPrestados--;
        }
    }

    @Override
    public String toString() {
        return "Usuario: " + getNombreCompleto() + " | Cédula: " + cedula + 
               " | Libros prestados: " + librosPrestados;
    }
}