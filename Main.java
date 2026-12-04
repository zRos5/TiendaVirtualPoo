package es.umh.poo.practica2.app;

/**
 * Punto de entrada de la aplicación Tienda Virtual POO.
 * Se limita a obtener la tienda y arrancarla; toda la lógica
 * de los menús está en {@link TiendaVirtual}.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public class Main {

    /**
     * Constructor privado: esta clase solo contiene el método main
     * y no debe instanciarse.
     */
    private Main() {
    }

    /**
     * Método principal del programa.
     *
     * @param args argumentos de línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        try {
            TiendaVirtual.getInstancia().iniciar();
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
}