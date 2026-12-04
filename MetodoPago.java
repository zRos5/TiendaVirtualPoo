package es.umh.poo.practica2.pagos;

import es.umh.poo.practica2.interfaces.IMostrable;

/**
 * Clase abstracta que representa una forma de pago.
 * Contiene el texto descriptivo común a todos los métodos de pago.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public abstract class MetodoPago implements IMostrable {

    /** Texto descriptivo del método de pago. */
    private String descripcion;

    /**
     * Crea un método de pago con su texto descriptivo.
     *
     * @param descripcion texto descriptivo del método de pago
     */
    public MetodoPago(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Devuelve el texto descriptivo.
     *
     * @return descripción del método de pago
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Devuelve el texto descriptivo del método de pago.
     *
     * @return cadena con la descripción
     */
    @Override
    public String dameCadena() {
        return descripcion;
    }
}