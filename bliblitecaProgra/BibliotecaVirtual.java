import java.util.Scanner;

public class BibliotecaVirtual {
    private static final Scanner scanner = new Scanner(System.in);
    private static final GestorBiblioteca gestor = new GestorBiblioteca();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");
            procesarOpcion(opcion);
        } while (opcion != 0);
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== Biblioteca Virtual ===");
        System.out.println("1. Agregar libro");
        System.out.println("2. Agregar usuario");
        System.out.println("3. Prestar libro");
        System.out.println("4. Devolver libro");
        System.out.println("5. Ver libros disponibles");
        System.out.println("6. Ver usuarios");
        System.out.println("7. Ver préstamos actuales");
        System.out.println("0. Salir");
    }

    private static void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> agregarLibro();
            case 2 -> agregarUsuario();
            case 3 -> prestarLibro();
            case 4 -> devolverLibro();
            case 5 -> mostrarLibros();
            case 6 -> mostrarUsuarios();
            case 7 -> mostrarPrestamos();
            case 0 -> System.out.println("¡Hasta luego!");
            default -> System.out.println("Opción no válida.");
        }
    }

    private static void agregarLibro() {
        System.out.println("\n--- Agregar Libro ---");
        System.out.print("Nombre del libro: ");
        String nombre = scanner.nextLine();
        System.out.print("Autor del libro: ");
        String autor = scanner.nextLine();
        
        System.out.println("\nGéneros disponibles:");
        Genero[] generos = Genero.values();
        for (int i = 0; i < generos.length; i++) {
            System.out.println((i + 1) + ". " + generos[i]);
        }
        
        int generoId = leerEntero("Seleccione el género (1-" + generos.length + "): ") - 1;
        if (generoId >= 0 && generoId < generos.length) {
            gestor.agregarLibro(new Libro(nombre, autor, generos[generoId]));
            System.out.println("Libro agregado con éxito.");
        } else {
            System.out.println("Género no válido.");
        }
    }

    private static void agregarUsuario() {
        System.out.println("\n--- Agregar Usuario ---");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();
        System.out.print("Cédula: ");
        String cedula = scanner.nextLine();

        gestor.agregarUsuario(new Usuario(nombre, apellido, cedula));
        System.out.println("Usuario agregado con éxito.");
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
            }
        }
    }

    private static void mostrarLibros() {
        System.out.println("\n--- Libros Disponibles ---");
        gestor.mostrarLibros();
    }

    private static void mostrarUsuarios() {
        System.out.println("\n--- Usuarios Registrados ---");
        gestor.mostrarUsuarios();
    }

    private static void mostrarPrestamos() {
        System.out.println("\n--- Préstamos Actuales ---");
        gestor.mostrarPrestamos();
    }

    private static void prestarLibro() {
        System.out.println("\n--- Prestar Libro ---");
        mostrarUsuarios();
        int idUsuario = leerEntero("ID del usuario: ");
        mostrarLibros();
        int idLibro = leerEntero("ID del libro: ");
        gestor.prestarLibro(idUsuario, idLibro);
    }

    private static void devolverLibro() {
        System.out.println("\n--- Devolver Libro ---");
        if (gestor.mostrarPrestamos()) {
            int idPrestamo = leerEntero("ID del préstamo a devolver: ");
            gestor.devolverLibro(idPrestamo);
        }
    }
}