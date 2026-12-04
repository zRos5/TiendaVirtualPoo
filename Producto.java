package es.umh.poo.practica2.productos;

import es.umh.poo.practica2.interfaces.IMostrable;

/**
 * Clase abstracta que representa un producto de la tienda.
 * Contiene los datos comunes a todas las categorías (alimentación,
 * libros y discos). No se puede instanciar directamente.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public abstract class Producto implements IMostrable {

    /** Porcentaje de impuesto que se aplica por defecto (21%). */
    public static final double IMPUESTO_POR_DEFECTO = 21.0;

    /** Código identificativo del producto. */
    private String codigo;

    /** Descripción del producto. */
    private String descripcion;

    /** Precio del producto sin impuestos. */
    private double precioSinImpuestos;

    /** Porcentaje de impuesto aplicado al producto. */
    private double porcentajeImpuesto;

    /**
     * Crea un producto con el impuesto por defecto (21%).
     *
     * @param codigo             código del producto
     * @param descripcion        descripción del producto
     * @param precioSinImpuestos precio sin impuestos
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public Producto(String codigo, String descripcion, double precioSinImpuestos) {
        this(codigo, descripcion, precioSinImpuestos, IMPUESTO_POR_DEFECTO);
    }

    /**
     * Crea un producto con un impuesto concreto.
     * Lo usan las subclases cuyo impuesto no es el general.
     *
     * @param codigo             código del producto
     * @param descripcion        descripción del producto
     * @param precioSinImpuestos precio sin impuestos
     * @param porcentajeImpuesto porcentaje de impuesto (por ejemplo, 4 para un 4%)
     * @throws IllegalArgumentException si el código o la descripción están vacíos,
     *                                  o si el precio o el impuesto son negativos
     */
    protected Producto(String codigo, String descripcion, double precioSinImpuestos,
                       double porcentajeImpuesto) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código del producto es obligatorio");
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción del producto es obligatoria");
        }
        if (precioSinImpuestos < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeImpuesto < 0) {
            throw new IllegalArgumentException("El impuesto no puede ser negativo");
        }
        this.codigo = codigo.trim();
        this.descripcion = descripcion.trim();
        this.precioSinImpuestos = precioSinImpuestos;
        this.porcentajeImpuesto = porcentajeImpuesto;
    }

    /**
     * Calcula el importe del impuesto de una unidad del producto.
     *
     * @return importe del impuesto en euros
     */
    public double getImporteImpuesto() {
        return precioSinImpuestos * porcentajeImpuesto / 100;
    }

    /**
     * Calcula el precio final con los impuestos incluidos.
     *
     * @return precio final en euros
     */
    public double getPrecioFinal() {
        return precioSinImpuestos + getImporteImpuesto();
    }

    /**
     * Devuelve el código del producto.
     *
     * @return código del producto
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Devuelve la descripción del producto.
     *
     * @return descripción del producto
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Devuelve el precio sin impuestos.
     *
     * @return precio sin impuestos en euros
     */
    public double getPrecioSinImpuestos() {
        return precioSinImpuestos;
    }

    /**
     * Devuelve el porcentaje de impuesto del producto.
     *
     * @return porcentaje de impuesto
     */
    public double getPorcentajeImpuesto() {
        return porcentajeImpuesto;
    }

    /**
     * Devuelve los datos del producto en una línea:
     * código, descripción, precio neto, impuesto y total.
     *
     * @return cadena con los datos del producto
     */
    @Override
    public String dameCadena() {
        return String.format("%-8s %-25s %8.2f€ %8.2f€ %8.2f€",
                codigo, descripcion, precioSinImpuestos,
                getImporteImpuesto(), getPrecioFinal());
    }
}