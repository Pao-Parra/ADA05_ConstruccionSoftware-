import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GestorInventarioTest {

    private GestorInventario gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorInventario();
    }

    @Test
    void calcularPrecioFinal_conDescuentoYClienteFrecuente_aplicaAmbos() {
        // Arrange
        double precioBase = 100.0;
        double descuento = 10.0;
        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, descuento, true);
        // Assert
        assertEquals(85.5, resultado, 0.001, "100 con 10% y 5% extra debe ser 85.5");
    }

    @Test
    void calcularPrecioFinal_conPrecioNegativo_lanzaExcepcion() {
        // Arrange
        double precioInvalido = -50.0;
        // Act y Assert
        assertThrows(IllegalArgumentException.class,
            () -> gestor.calcularPrecioFinal(precioInvalido, 10.0, false));
    }

    @Test
    void calcularPrecioFinal_conDescuentoMayorA100_lanzaExcepcion() {
        // Arrange
        double descuentoInvalido = 150.0;
        // Act y Assert
        assertThrows(IllegalArgumentException.class,
            () -> gestor.calcularPrecioFinal(100.0, descuentoInvalido, false));
    }

    @Test
    void calcularPrecioFinal_conDescuentoNegativo_lanzaExcepcion() {
        // Arrange
        double descuentoInvalido = -10.0;
        // Act y Assert
        assertThrows(IllegalArgumentException.class,
            () -> gestor.calcularPrecioFinal(100.0, descuentoInvalido, false));
    }

    @Test
    void hayStockSuficiente_conStockIgualALoSolicitado_devuelveTrue() {
        // Arrange
        int stock = 10;
        int solicitado = 10;
        // Act
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);
        // Assert
        assertTrue(resultado, "Con stock igual a lo pedido sí alcanza");
    }

    @Test
    void hayStockSuficiente_conStockMenor_devuelveFalse() {
        // Arrange
        int stock = 5;
        int solicitado = 10;
        // Act
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);
        // Assert
        assertFalse(resultado, "Con stock menor a lo pedido no alcanza");
    }

    @Test
    void generarCodigoLote_conCategoriaNula_devuelveNull() {
        // Arrange
        String categoria = null;
        // Act
        String codigo = gestor.generarCodigoLote(categoria, 7);
        // Assert
        assertNull(codigo, "Una categoría nula debe devolver null");
    }

    @Test
    void generarCodigoLote_conNumeroCero_lanzaExcepcion() {
        // Arrange
        int numeroInvalido = 0;
        // Act y Assert
        assertThrows(IllegalArgumentException.class,
            () -> gestor.generarCodigoLote("ROPA", numeroInvalido));
    }
}