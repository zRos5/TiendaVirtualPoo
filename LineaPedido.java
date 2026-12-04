package es.umh.poo.practica2.pedidos;

import es.umh.poo.practica2.interfaces.IMostrable;
import es.umh.poo.practica2.productos.Producto;

/**
 * Línea de un carrito o de un pedido: un producto
 * y el número de unidades elegidas.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public class LineaPedido implements IMostrable {

    /** Producto de la línea. */
    private Producto producto;

    /** Número de unidades del producto. */
    private int cantidad;

    /**
     * Crea una línea de pedido.
     *
     * @param producto producto elegido
     * @param cantidad número de unidades
     * @throws IllegalArgumentException si el producto es nulo o la cantidad es menor que 1
     */
    public LineaPedido(Producto producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        if (cantidad < 1) {
            throw new IllegalArgumentException("La cantidad debe ser al menos 1");
        }
        this.producto = producto;
        this.cantidad = cantidad;
    }

    /**
     * Devuelve la cabecera de la tabla de líneas, alineada con dameCadena().
     *
     * @return cadena con los títulos de las columnas
     */
    public static String cabecera() {
        return String.format("%-8s %-25s %9s %4s %9s %9s",
                "CODIGO", "DESCRIPCION", "P. NETO", "CANT", "IMPUESTO", "TOTAL");
    }

    /**
     * Devuelve el producto de la línea.
     *
     * @return producto
     */
    public Producto getProducto() {
        return producto;
    }

    /**
     * Devuelve el número de unidades.
     *
     * @return cantidad de unidades
     */
    public int getCantidad() {
        return cantidad;
    }

    /**
     * Suma unidades a la línea (cuando se vuelve a elegir el mismo producto).
     *
     * @param unidades unidades a sumar
     * @throws IllegalArgumentException si las unidades son menores que 1
     */
    public void sumarCantidad(int unidades) {
        if (unidades < 1) {
            throw new IllegalArgumentException("La cantidad debe ser al menos 1");
        }
        this.cantidad += unidades;
    }

    /**
     * Calcula el importe neto de la línea (sin impuestos).
     *
     * @return importe neto en euros
     */
    public double getNeto() {
        return producto.getPrecioSinImpuestos() * cantidad;
    }

    /**
     * Calcula el importe de los impuestos de la línea.
     *
     * @return impuestos en euros
     */
    public double getImpuestos() {
        return producto.getImporteImpuesto() * cantidad;
    }

    /**
     * Calcula el importe total de la línea (con impuestos).
     *
     * @return total en euros
     */
    public double getTotal() {
        return producto.getPrecioFinal() * cantidad;
    }

    /**
     * Devuelve la línea con código, descripción, precio neto,
     * cantidad, impuestos y total.
     *
     * @return cadena con los datos de la línea
     */
    @Override
    public String dameCadena() {
        return String.format("%-8s %-25s %8.2f€ %4d %8.2f€ %8.2f€",
                producto.getCodigo(), producto.getDescripcion(),
                producto.getPrecioSinImpuestos(), cantidad,
                getImpuestos(), getTotal());
    }
}