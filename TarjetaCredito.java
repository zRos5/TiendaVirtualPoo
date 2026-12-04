package es.umh.poo.practica2.pagos;

/**
 * Pago mediante tarjeta de crédito. Guarda el tipo de tarjeta,
 * el número, la fecha de caducidad, el CVC y el titular.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public class TarjetaCredito extends MetodoPago {

    /** Tipo de tarjeta (VISA, 4B, Euro600 o American Express). */
    private TipoTarjeta tipo;

    /** Número de la tarjeta con formato 0000 0000 0000 0000. */
    private String numero;

    /** Fecha de caducidad con formato MM/aa. */
    private String fechaCaducidad;

    /** Código de seguridad CVC. */
    private String cvc;

    /** Titular que aparece en la tarjeta. */
    private String titular;

    /**
     * Crea un método de pago con tarjeta de crédito, comprobando
     * que todos los datos tienen el formato correcto.
     *
     * @param tipo           tipo de tarjeta
     * @param numero         número de la tarjeta (16 dígitos, con o sin espacios)
     * @param fechaCaducidad fecha de caducidad (MM/aa)
     * @param cvc            código CVC (3 dígitos)
     * @param titular        titular de la tarjeta
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public TarjetaCredito(TipoTarjeta tipo, String numero, String fechaCaducidad,
                          String cvc, String titular) {
        super("Tarjeta de crédito");
        if (tipo == null) {
            throw new IllegalArgumentException("Debe indicar el tipo de tarjeta");
        }
        this.tipo = tipo;
        this.numero = validarNumero(numero);
        this.fechaCaducidad = validarCaducidad(fechaCaducidad);
        this.cvc = validarCvc(cvc);
        this.titular = validarTitular(titular);
    }

    /**
     * Comprueba que el número tiene 16 dígitos y lo devuelve
     * con el formato 0000 0000 0000 0000.
     *
     * @param numero número introducido
     * @return número con formato
     * @throws IllegalArgumentException si no tiene 16 dígitos
     */
    private String validarNumero(String numero) {
        if (numero == null) {
            throw new IllegalArgumentException("El número de tarjeta es obligatorio");
        }
        String soloDigitos = numero.replace(" ", "");
        if (!soloDigitos.matches("\\d{16}")) {
            throw new IllegalArgumentException("El número de tarjeta debe tener 16 dígitos");
        }
        return soloDigitos.substring(0, 4) + " " + soloDigitos.substring(4, 8) + " "
                + soloDigitos.substring(8, 12) + " " + soloDigitos.substring(12, 16);
    }

    /**
     * Comprueba que la fecha de caducidad tiene el formato MM/aa.
     *
     * @param fecha fecha introducida
     * @return la misma fecha si es válida
     * @throws IllegalArgumentException si el formato no es correcto
     */
    private String validarCaducidad(String fecha) {
        if (fecha == null || !fecha.trim().matches("(0[1-9]|1[0-2])/\\d{2}")) {
            throw new IllegalArgumentException("La fecha de caducidad debe tener el formato MM/aa");
        }
        return fecha.trim();
    }

    /**
     * Comprueba que el CVC tiene 3 dígitos.
     *
     * @param cvc código introducido
     * @return el mismo código si es válido
     * @throws IllegalArgumentException si no tiene 3 dígitos
     */
    private String validarCvc(String cvc) {
        if (cvc == null || !cvc.trim().matches("\\d{3}")) {
            throw new IllegalArgumentException("El CVC debe tener 3 dígitos");
        }
        return cvc.trim();
    }

    /**
     * Comprueba que el titular no está vacío.
     *
     * @param titular titular introducido
     * @return el titular sin espacios sobrantes
     * @throws IllegalArgumentException si está vacío
     */
    private String validarTitular(String titular) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("El titular no puede estar vacío");
        }
        return titular.trim();
    }

    /**
     * Devuelve el tipo de tarjeta.
     *
     * @return tipo de tarjeta
     */
    public TipoTarjeta getTipo() {
        return tipo;
    }

    /**
     * Devuelve el número de la tarjeta.
     *
     * @return número con formato 0000 0000 0000 0000
     */
    public String getNumero() {
        return numero;
    }

    /**
     * Devuelve la fecha de caducidad.
     *
     * @return fecha de caducidad (MM/aa)
     */
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    /**
     * Devuelve el CVC.
     *
     * @return código CVC
     */
    public String getCvc() {
        return cvc;
    }

    /**
     * Devuelve el titular.
     *
     * @return titular de la tarjeta
     */
    public String getTitular() {
        return titular;
    }

    /**
     * Devuelve los datos de la tarjeta ocultando el número
     * salvo los 4 últimos dígitos.
     *
     * @return cadena con los datos de la tarjeta
     */
    @Override
    public String dameCadena() {
        String ultimos = numero.substring(numero.length() - 4);
        return super.dameCadena() + " - " + tipo + " **** " + ultimos
                + " (" + titular + ", caduca " + fechaCaducidad + ")";
    }
}