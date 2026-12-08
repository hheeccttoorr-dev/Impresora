// Clase de prueba
public class TestImpresora {
    public static void main() {
        // Creamos una impresora
        Impresora impresora = new Impresora();

        // Llamamos a cada versión de imprimir(): Java elige cuál usar según los datos que le pasamos
        // Entero:
        impresora.imprimir(7);
        // Decimal:
        impresora.imprimir(5.9);
        // Texto:
        impresora.imprimir("Hola Mundo");
        // Texto repetido 3 veces:
        impresora.imprimir("Hola Mundo", 3);
    }
}
