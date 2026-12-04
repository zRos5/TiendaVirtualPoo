package es.umh.poo.practica2.clientes;

/**
 * Cliente invitado. Solo tiene los datos mínimos (correo, nombre,
 * apellidos y dirección), que se piden al formalizar la compra.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public class ClienteOcasional extends Cliente {

    /**
     * Crea un cliente ocasional.
     *
     * @param correo    correo electrónico
     * @param nombre    nombre
     * @param apellidos apellidos
     * @param direccion dirección
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public ClienteOcasional(String correo, String nombre, String apellidos, String direccion) {
        super(correo, nombre, apellidos, direccion);
    }

    /**
     * Devuelve los datos del cliente indicando que es invitado.
     *
     * @return cadena con los datos del cliente
     */
    @Override
    public String dameCadena() {
        return super.dameCadena() + " [invitado]";
    }
}