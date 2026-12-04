package es.umh.poo.practica2.pagos;

/**
 * Tipos de tarjeta de crédito admitidos por la tienda.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public enum TipoTarjeta {

    /** Tarjeta VISA. */
    VISA("VISA"),

    /** Tarjeta 4B. */
    CUATRO_B("4B"),

    /** Tarjeta Euro600. */
    EURO600("Euro600"),

    /** Tarjeta American Express. */
    AMERICAN_EXPRESS("American Express");

    /** Nombre del tipo de tarjeta tal y como se muestra al usuario. */
    private final String nombre;

    /**
     * Crea un tipo de tarjeta con su nombre visible.
     *
     * @param nombre nombre que se muestra por pantalla
     */
    TipoTarjeta(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el nombre visible del tipo de tarjeta.
     *
     * @return nombre del tipo de tarjeta
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve el nombre visible en lugar del nombre interno (por ejemplo,
     * "4B" en vez de "CUATRO_B").
     *
     * @return nombre del tipo de tarjeta
     */
    @Override
    public String toString() {
        return nombre;
    }
}