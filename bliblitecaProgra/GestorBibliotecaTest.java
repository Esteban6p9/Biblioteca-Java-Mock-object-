import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class GestorBibliotecaTest{
    private GestorBiblioteca gestor;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private Usuario usuarioMock;
    private Libro libroMock;
    Prestamo prestamo; 
    @BeforeEach
    public void setUp(){
        MockitoAnnotations.openMocks(this); 
        gestor = new GestorBiblioteca();
        System.setOut(new PrintStream(outContent));
    }
    @Test 
    public void validarDevolucion_delLibroPrestado(){
        gestor.agregarUsuario(usuarioMock);
        gestor.agregarLibro(libroMock);
        when(usuarioMock.getLibrosPrestados()).thenReturn(1);
        when(libroMock.estaPrestado()).thenReturn(true);
        Prestamo prestamo = new Prestamo(usuarioMock, libroMock);
        gestor.prestamos.add(prestamo);
        gestor.devolverLibro(0);
        assertTrue(outContent.toString().contains("Libro devuelto con éxito"));
        outContent.reset();
        gestor.devolverLibro(0);
        assertTrue(outContent.toString().contains("ID de préstamo no válido."));
    }
}