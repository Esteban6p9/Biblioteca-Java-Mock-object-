public enum Genero {
    CIENCIA_FICCION("Ciencia Ficción"),
    FANTASIA("Fantasía"),
    ROMANCE("Romance"),
    ACCION("Acción"),
    ECONOMIA("Economía"),
    CLASICO("Clásico");
    private final String nombre;
    Genero(String nombre){
        this.nombre = nombre;
    }
    @Override
    public String toString(){
        return nombre;
    }
}