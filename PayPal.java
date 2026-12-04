package es.umh.poo.practica2.pagos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Pago mediante PayPal. Guarda el código de usuario
 * y la fecha de alta de la cuenta.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public class PayPal extends MetodoPago {

    /** Código de usuario en PayPal. */
    private String usuario;

    /** Fecha de alta de la cuenta PayPal. */
    private LocalDate fechaAlta;

    /**
     * Crea un método de pago PayPal.
     *
     * @param usuario   código de usuario en PayPal
     * @param fechaAlta fecha de alta de la cuenta
     * @throws IllegalArgumentException si el usuario está vacío o la fecha es futura
     */
    public PayPal(String usuario, LocalDate fechaAlta) {
        super("PayPal");
        if (usuario == null || usuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El usuario de PayPal no puede estar vacío");
        }
        if (fechaAlta == null || fechaAlta.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de alta no puede ser futura");
        }
        this.usuario = usuario.trim();
        this.fechaAlta = fechaAlta;
    }

    /**
     * Devuelve el usuario de PayPal.
     *
     * @return código de usuario en PayPal
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * Devuelve la fecha de alta.
     *
     * @return fecha de alta de la cuenta
     */
    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    /**
     * Devuelve los datos de la cuenta PayPal.
     *
     * @return cadena con el usuario y la fecha de alta
     */
    @Override
    public String dameCadena() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return super.dameCadena() + " - Usuario: " + usuario
                + " (alta: " + fechaAlta.format(formato) + ")";
    }
}