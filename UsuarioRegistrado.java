package es.umh.poo.practica2.clientes;

import java.time.LocalDate;
import java.util.ArrayList;

import es.umh.poo.practica2.pagos.MetodoPago;
import es.umh.poo.practica2.pagos.PayPal;
import es.umh.poo.practica2.pagos.TarjetaCredito;
import es.umh.poo.practica2.pagos.TipoTarjeta;
import es.umh.poo.practica2.pedidos.Pedido;

/**
 * Cliente registrado. Además de los datos básicos guarda la contraseña,
 * la fecha de nacimiento, los pedidos realizados, las formas de pago
 * utilizadas y las direcciones de envío almacenadas.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public class UsuarioRegistrado extends Cliente {

    /** Contraseña para validar la entrada. */
    private String password;

    /** Fecha de nacimiento del usuario. */
    private LocalDate fechaNacimiento;

    /** Pedidos realizados por el usuario. */
    private ArrayList<Pedido> pedidos;

    /** Formas de pago utilizadas por el usuario. */
    private ArrayList<MetodoPago> formasPago;

    /** Direcciones de envío almacenadas. */
    private ArrayList<String> direccionesEnvio;

    /**
     * Crea un usuario registrado. La dirección indicada se guarda
     * también como primera dirección de envío.
     *
     * @param correo          correo electrónico
     * @param password        contraseña
     * @param nombre          nombre
     * @param apellidos       apellidos
     * @param direccion       dirección
     * @param fechaNacimiento fecha de nacimiento
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public UsuarioRegistrado(String correo, String password, String nombre,
                             String apellidos, String direccion, LocalDate fechaNacimiento) {
        super(correo, nombre, apellidos, direccion);
        this.password = comprobarTexto(password, "contraseña");
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de nacimiento no es válida");
        }
        this.fechaNacimiento = fechaNacimiento;
        this.pedidos = new ArrayList<Pedido>();
        this.formasPago = new ArrayList<MetodoPago>();
        this.direccionesEnvio = new ArrayList<String>();
        this.direccionesEnvio.add(getDireccion());
    }

    /**
     * Comprueba si la contraseña introducida es correcta.
     *
     * @param intento contraseña introducida por el usuario
     * @return true si coincide con la contraseña guardada
     */
    public boolean validarPassword(String intento) {
        return password.equals(intento);
    }

    /**
     * Devuelve la fecha de nacimiento.
     *
     * @return fecha de nacimiento del usuario
     */
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    /**
     * Devuelve los pedidos realizados.
     *
     * @return lista de pedidos del usuario
     */
    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }

    /**
     * Devuelve las formas de pago utilizadas.
     *
     * @return lista de formas de pago del usuario
     */
    public ArrayList<MetodoPago> getFormasPago() {
        return formasPago;
    }

    /**
     * Devuelve las direcciones de envío almacenadas.
     *
     * @return lista de direcciones de envío
     */
    public ArrayList<String> getDireccionesEnvio() {
        return direccionesEnvio;
    }

    /**
     * Añade un pedido al historial del usuario.
     *
     * @param pedido pedido realizado
     */
    public void agregarPedido(Pedido pedido) {
        pedidos.add(pedido);
    }

    /**
     * Guarda una forma de pago si todavía no estaba almacenada.
     *
     * @param metodo forma de pago utilizada
     */
    public void agregarFormaPago(MetodoPago metodo) {
        if (!formasPago.contains(metodo)) {
            formasPago.add(metodo);
        }
    }

    /**
     * Guarda una dirección de envío si todavía no estaba almacenada.
     *
     * @param direccion dirección de envío
     */
    public void agregarDireccionEnvio(String direccion) {
        if (!direccionesEnvio.contains(direccion)) {
            direccionesEnvio.add(direccion);
        }
    }

    /**
     * Devuelve los datos del usuario indicando cuántos pedidos ha hecho.
     *
     * @return cadena con los datos del usuario
     */
    @Override
    public String dameCadena() {
        return super.dameCadena() + " - Pedidos realizados: " + pedidos.size();
    }

    /**
     * Crea la lista de usuarios registrados de la tienda.
     * Algunos usuarios ya tienen formas de pago guardadas.
     *
     * @return lista con los usuarios registrados
     */
    public static ArrayList<UsuarioRegistrado> obtenerElementos() {
        ArrayList<UsuarioRegistrado> lista = new ArrayList<UsuarioRegistrado>();

        UsuarioRegistrado madrid = new UsuarioRegistrado("usu@realmadrid.com", "BestTe@mOfW0rld",
                "Real Madrid", "Mejor equipo del mundo", "Av. Concha Espina 1, Madrid",
                LocalDate.of(1902, 3, 6));
        madrid.agregarFormaPago(new TarjetaCredito(TipoTarjeta.VISA, "1111 2222 3333 4444",
                "05/29", "123", "Real Madrid CF"));
        lista.add(madrid);

        UsuarioRegistrado pepe = new UsuarioRegistrado("pepe@mail.com", "1234",
                "Pepe", "Perez", "Av. España 34, 03005 Alicante", LocalDate.of(1990, 5, 12));
        pepe.agregarFormaPago(new PayPal("pepico", LocalDate.of(2015, 12, 12)));
        lista.add(pepe);

        lista.add(new UsuarioRegistrado("ana@mail.com", "abcd",
                "Ana", "Lopez", "Calle Mayor 5, Murcia", LocalDate.of(1995, 8, 3)));
        lista.add(new UsuarioRegistrado("luis@mail.com", "pass",
                "Luis", "Garcia", "Calle Sol 12, Elche", LocalDate.of(1988, 11, 25)));
        lista.add(new UsuarioRegistrado("marta@mail.com", "qwerty",
                "Marta", "Ruiz", "Plaza Nueva 3, Orihuela", LocalDate.of(2000, 2, 14)));
        return lista;
    }
}