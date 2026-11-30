# ADA 05 - Gestor de Inventario

Proyecto Maven con pruebas unitarias JUnit 5 y documentación Javadoc.

## Defectos corregidos (versión 1.1)
- **calcularPrecioFinal:** no validaba el descuento. Ahora lanza IllegalArgumentException si es menor a 0 o mayor a 100.
- **hayStockSuficiente:** usaba `>` en lugar de `>=`. Ahora acepta stock exactamente igual a lo solicitado.
- **generarCodigoLote:** aceptaba números de lote cero o negativos. Ahora lanza IllegalArgumentException.

## Pruebas
Clase `GestorInventarioTest` con 3 pruebas JUnit 5 siguiendo AAA y FIRST.

## Documentación
El Javadoc en HTML está en la carpeta `docs/`.

file:///C:/Users/paola/OneDrive/Documents/5toSEMESTRE/CONSTRUCCION_SOFTWARE/ADA05/docs/package-summary.html 
