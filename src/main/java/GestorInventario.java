/**
 * Clase que gestiona operaciones básicas de inventario:
 * cálculo de precios con descuento, validación de stock
 * y generación de códigos de lote.
 *
 * @author Pao Parra
 * @version 1.1
 */
public class GestorInventario {

    /**
     * Calcula el precio final de un producto aplicando un porcentaje de descuento.
     * Si el cliente es frecuente, se aplica un 5% adicional sobre el total ya descontado.
     *
     * @param precioBase precio original del producto, no puede ser negativo
     * @param porcentajeDescuento porcentaje de descuento, debe estar entre 0 y 100
     * @param esClienteFrecuente true si el cliente recibe el 5% adicional
     * @return el precio final con los descuentos aplicados
     * @throws IllegalArgumentException si el precio es negativo o el descuento está fuera del rango 0 a 100
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Verifica si el stock disponible alcanza para cubrir la cantidad solicitada.
     * Un stock igual a la cantidad solicitada se considera suficiente.
     *
     * @param stockActual unidades disponibles, no puede ser negativo
     * @param cantidadSolicitada unidades pedidas, debe ser mayor a 0
     * @return true si el stock es mayor o igual a lo solicitado; false si no alcanza o los datos son inválidos
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera un código de lote con el formato CATEGORIA-numero.
     * La categoría se limpia de espacios y se convierte a mayúsculas.
     *
     * @param categoria nombre de la categoría del producto
     * @param numero número de lote, debe ser mayor a 0
     * @return el código de lote generado, o null si la categoría es nula o vacía
     * @throws IllegalArgumentException si el número de lote es cero o negativo
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de lote debe ser mayor a 0");
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}