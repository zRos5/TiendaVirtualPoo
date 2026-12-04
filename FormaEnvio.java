package es.umh.poo.practica2.pedidos;

import es.umh.poo.practica2.interfaces.IMostrable;

/**
 * Formas de envío disponibles en la tienda virtual.
 * Cada una guarda su texto descriptivo, coste, plazo de entrega
 * y una descripción detallada.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public enum FormaEnvio implements IMostrable {

    /** Entrega el mismo día. */
    ENTREGA_HOY("Entrega hoy", 9.99, "mismo día",
            "Entrega el mismo día de la compra"),

    /** Entrega al día siguiente. */
    ENVIO_1_DIA("Envío 1 día", 5.0, "al día siguiente",
            "Entrega al día siguiente de la compra"),

    /** Entrega en 3 días laborales. */
    ENVIO_EXPRES("Envío exprés", 3.45, "3 días laborales",
            "Entrega en un máximo de 3 días laborales"),

    /** Entrega gratuita en 5 días laborales. */
    ENVIO_ESTANDAR("Envío estándar", 0.0, "5 días laborales",
            "Entrega gratuita en un máximo de 5 días laborales");

    /** Texto descriptivo de la forma de envío. */
    private final String texto;

    /** Coste del envío en euros. */
    private final double coste;

    /** Plazo de entrega. */
    private final String plazo;

    /** Descripción detallada de la forma de envío. */
    private final String descripcionDetallada;

    /**
     * Crea una forma de envío.
     *
     * @param texto                texto descriptivo
     * @param coste                coste del envío en euros
     * @param plazo                plazo de entrega
     * @param descripcionDetallada descripción detallada
     */
    FormaEnvio(String texto, double coste, String plazo, String descripcionDetallada) {
        this.texto = texto;
        this.coste = coste;
        this.plazo = plazo;
        this.descripcionDetallada = descripcionDetallada;
    }

    /**
     * Devuelve el texto descriptivo.
     *
     * @return texto de la forma de envío
     */
    public String getTexto() {
        return texto;
    }

    /**
     * Devuelve el coste del envío.
     *
     * @return coste en euros
     */
    public double getCoste() {
        return coste;
    }

    /**
     * Devuelve el plazo de entrega.
     *
     * @return plazo de entrega
     */
    public String getPlazo() {
        return plazo;
    }

    /**
     * Devuelve la descripción detallada.
     *
     * @return descripción detallada de la forma de envío
     */
    public String getDescripcionDetallada() {
        return descripcionDetallada;
    }

    /**
     * Devuelve la forma de envío con el formato del menú,
     * por ejemplo: "Entrega hoy (9,99€, mismo día)".
     *
     * @return cadena con la forma de envío
     */
    @Override
    public String dameCadena() {
        String precio = (coste == 0) ? "gratis" : String.format("%.2f€", coste);
        return texto + " (" + precio + ", " + plazo + ")";
    }
}