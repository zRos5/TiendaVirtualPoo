package es.umh.poo.practica2.interfaces;

/**
 * Interfaz que estandariza la forma de mostrar por pantalla
 * los datos de cualquier objeto de la tienda virtual.
 * Todas las clases que la implementen deben definir
 * cómo se convierten a texto.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public interface IMostrable {

    /**
     * Devuelve los datos del objeto formateados como cadena
     * para poder mostrarlos por pantalla.
     *
     * @return cadena con la información del objeto
     */
    String dameCadena();
}