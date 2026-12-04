package es.umh.poo.practica2.productos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 * Producto de alimentación. Guarda la fecha de caducidad
 * y tiene un tipo impositivo fijo del 4%.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public class Alimentacion extends Producto {

    /** Porcentaje de impuesto de los productos de alimentación. */
    private static final double IMPUESTO_ALIMENTACION = 4.0;

    /** Fecha de caducidad del producto. */
    private LocalDate fechaCaducidad;

    /**
     * Crea un producto de alimentación con impuesto del 4%.
     *
     * @param codigo             código del producto
     * @param descripcion        descripción del producto
     * @param precioSinImpuestos precio sin impuestos
     * @param fechaCaducidad     fecha de caducidad
     */
    public Alimentacion(String codigo, String descripcion, double precioSinImpuestos,
                        LocalDate fechaCaducidad) {
        super(codigo, descripcion, precioSinImpuestos, IMPUESTO_ALIMENTACION);
        this.fechaCaducidad = fechaCaducidad;
    }

    /**
     * Devuelve la fecha de caducidad.
     *
     * @return fecha de caducidad del producto
     */
    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    /**
     * Devuelve los datos del producto añadiendo la fecha de caducidad.
     *
     * @return cadena con los datos del producto
     */
    @Override
    public String dameCadena() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return super.dameCadena() + "  Caduca: " + fechaCaducidad.format(formato);
    }

    /**
     * Crea la lista de productos de alimentación de la tienda.
     *
     * @return lista con los productos de alimentación disponibles
     */
    public static ArrayList<Alimentacion> obtenerElementos() {
        ArrayList<Alimentacion> lista = new ArrayList<Alimentacion>();
        lista.add(new Alimentacion("RF34", "Jamón ibérico", 123, LocalDate.of(2027, 3, 15)));
        lista.add(new Alimentacion("RF25", "Lomito", 12, LocalDate.of(2027, 1, 20)));
        lista.add(new Alimentacion("RF40", "Queso manchego", 18.5, LocalDate.of(2027, 5, 10)));
        lista.add(new Alimentacion("RF41", "Aceite de oliva", 9.9, LocalDate.of(2028, 2, 1)));
        lista.add(new Alimentacion("RF42", "Turrón de Jijona", 6.75, LocalDate.of(2027, 12, 31)));
        return lista;
    }
}