package es.umh.poo.practica2.clientes;

import es.umh.poo.practica2.interfaces.IMostrable;

/**
 * Clase abstracta que representa un cliente de la tienda.
 * Contiene los datos comunes a clientes ocasionales y registrados:
 * correo electrónico, nombre, apellidos y dirección.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public abstract class Cliente implements IMostrable {

    /** Correo electrónico del cliente. */
    private String correo;

    /** Nombre del cliente. */
    private String nombre;

    /** Apellidos del cliente. */
    private String apellidos;

    /** Dirección del cliente. */
    private String direccion;

    /**
     * Crea un cliente comprobando que los datos son válidos.
     *
     * @param correo    correo electrónico
     * @param nombre    nombre
     * @param apellidos apellidos
     * @param direccion dirección
     * @throws IllegalArgumentException si algún dato está vacío o el correo no es válido
     */
    public Cliente(String correo, String nombre, String apellidos, String direccion) {
        if (correo == null || !correo.trim().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            throw new IllegalArgumentException("El correo electrónico no es válido");
        }
        this.correo = correo.trim();
        this.nombre = comprobarTexto(nombre, "nombre");
        this.apellidos = comprobarTexto(apellidos, "apellidos");
        this.direccion = comprobarTexto(direccion, "dirección");
    }

    /**
     * Comprueba que un texto obligatorio no está vacío.
     *
     * @param texto texto a comprobar
     * @param campo nombre del campo, para el mensaje de error
     * @return el texto sin espacios sobrantes
     * @throws IllegalArgumentException si el texto está vacío
     */
    protected static String comprobarTexto(String texto, String campo) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo " + campo + " es obligatorio");
        }
        return texto.trim();
    }

    /**
     * Devuelve el correo electrónico.
     *
     * @return correo electrónico del cliente
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Devuelve el nombre.
     *
     * @return nombre del cliente
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve los apellidos.
     *
     * @return apellidos del cliente
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * Devuelve la dirección.
     *
     * @return dirección del cliente
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     * Cambia la dirección del cliente.
     *
     * @param direccion nueva dirección
     * @throws IllegalArgumentException si la dirección está vacía
     */
    public void setDireccion(String direccion) {
        this.direccion = comprobarTexto(direccion, "dirección");
    }

    /**
     * Devuelve el nombre completo y el correo del cliente.
     *
     * @return cadena con los datos del cliente
     */
    @Override
    public String dameCadena() {
        return nombre + " " + apellidos + " (" + correo + ")";
    }
}