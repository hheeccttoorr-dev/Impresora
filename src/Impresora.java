// Sobrecarga de métodos
public class Impresora{

    // Versión para números enteros
    public void imprimir (int numero) {
        System.out.println("Entero: " + numero);
    }
    // Versión para texto
    public void imprimir(String texto){
            System.out.println("Texto: " + texto);
    }

    // Versión para números decimales
    public void imprimir(double numero){
        System.out.println("Decimal: " + numero);
    };
    // Versión que repite el texto las veces indicadas
    public void imprimir(String texto, int veces){
        // Imprime el texto una vez por cada vuelta del bucle
        for (int i = 0; i < veces; i++) {
            System.out.println(texto);
        }
    }

    /*
     Si se añade temporalmente: public String imprimir(int numero)
     (mismo parámetro que imprimir(int numero), distinto tipo de retorno)
     el compilador da el error:
     method imprimir(int) is already defined in class Impresora
     El tipo de retorno no basta para distinguir métodos: al llamar a
     impresora.imprimir(7) el compilador solo mira el nombre y los parámetros,
     y no sabría cuál de los dos usar. Por eso esa línea se borra.
     */
}
