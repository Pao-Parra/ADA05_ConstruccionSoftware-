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
    void calcularPrecioFinal_validaDescuentosNormalesYLimite() {
        // Arrange
        double precioBase = 100.0;
        double descuentoValido = 10.0;
        double descuentoInvalido = 150.0;
        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, descuentoValido, true);
        // Assert
        assertEquals(85.5, resultado, 0.001, "100 con 10% y 5% extra debe ser 85.5");
        assertThrows(IllegalArgumentException.class,
            () -> gestor.calcularPrecioFinal(precioBase, descuentoInvalido, false));
    }

    @Test
    void hayStockSuficiente_conStockExactoYMenor() {
        // Arrange
        int stockExacto = 10;
        int stockMenor = 5;
        int solicitado = 10;
        // Act
        boolean alcanzaExacto = gestor.hayStockSuficiente(stockExacto, solicitado);
        boolean alcanzaMenor = gestor.hayStockSuficiente(stockMenor, solicitado);
        // Assert
        assertTrue(alcanzaExacto, "Con stock igual a lo pedido sí alcanza");
        assertFalse(alcanzaMenor, "Con stock menor a lo pedido no alcanza");
    }

    @Test
    void generarCodigoLote_conCategoriaNulaYNumeroInvalido() {
        // Arrange
        String categoriaNula = null;
        int numeroInvalido = 0;
        // Act
        String codigo = gestor.generarCodigoLote(categoriaNula, 7);
        // Assert
        assertNull(codigo, "Una categoría nula debe devolver null");
        assertThrows(IllegalArgumentException.class,
            () -> gestor.generarCodigoLote("ROPA", numeroInvalido));
    }
}