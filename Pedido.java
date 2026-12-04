package es.umh.poo.practica2.pedidos;

import java.util.ArrayList;

import es.umh.poo.practica2.clientes.Cliente;
import es.umh.poo.practica2.interfaces.IMostrable;
import es.umh.poo.practica2.pagos.MetodoPago;

/**
 * Pedido de un cliente. Guarda la forma de pago, la dirección de envío,
 * la forma de envío y las líneas de productos, y calcula los importes.
 * El número de pedido es secuencial y solo se asigna al confirmarlo.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public class Pedido implements IMostrable {

    /** Último número de pedido asignado (contador secuencial en memoria). */
    private static int ultimoNumero = 0;

    /** Número del pedido (0 mientras no esté confirmado). */
    private int numero;

    /** Cliente que realiza el pedido. */
    private Cliente cliente;

    /** Forma de pago del pedido. */
    private MetodoPago metodoPago;

    /** Dirección de envío del pedido. */
    private String direccionEnvio;

    /** Forma de envío del pedido. */
    private FormaEnvio formaEnvio;

    /** Líneas de productos del pedido. */
    private ArrayList<LineaPedido> lineas;

    /**
     * Crea un pedido sin confirmar. Las líneas se copian para que el
     * pedido no cambie aunque después se modifique o vacíe el carrito.
     *
     * @param cliente        cliente que hace el pedido
     * @param metodoPago     forma de pago
     * @param direccionEnvio dirección de envío
     * @param formaEnvio     forma de envío
     * @param lineas         líneas de productos
     * @throws IllegalArgumentException si falta algún dato o no hay productos
     */
    public Pedido(Cliente cliente, MetodoPago metodoPago, String direccionEnvio,
                  FormaEnvio formaEnvio, ArrayList<LineaPedido> lineas) {
        if (cliente == null || metodoPago == null || formaEnvio == null) {
            throw new IllegalArgumentException("Faltan datos para crear el pedido");
        }
        if (direccionEnvio == null || direccionEnvio.trim().isEmpty()) {
            throw new IllegalArgumentException("La dirección de envío es obligatoria");
        }
        if (lineas == null || lineas.isEmpty()) {
            throw new IllegalArgumentException("El pedido debe tener al menos un producto");
        }
        this.numero = 0;
        this.cliente = cliente;
        this.metodoPago = metodoPago;
        this.direccionEnvio = direccionEnvio.trim();
        this.formaEnvio = formaEnvio;
        this.lineas = new ArrayList<LineaPedido>();
        for (LineaPedido l : lineas) {
            this.lineas.add(new LineaPedido(l.getProducto(), l.getCantidad()));
        }
    }

    /**
     * Confirma el pedido y le asigna el siguiente número secuencial.
     *
     * @throws IllegalStateException si el pedido ya estaba confirmado
     */
    public void confirmar() {
        if (numero != 0) {
            throw new IllegalStateException("El pedido ya está confirmado");
        }
        ultimoNumero++;
        numero = ultimoNumero;
    }

    /**
     * Indica si el pedido está confirmado.
     *
     * @return true si ya tiene número asignado
     */
    public boolean isConfirmado() {
        return numero != 0;
    }

    /**
     * Devuelve el número del pedido.
     *
     * @return número del pedido (0 si no está confirmado)
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Devuelve el cliente del pedido.
     *
     * @return cliente
     */
    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Devuelve la forma de pago.
     *
     * @return forma de pago
     */
    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    /**
     * Devuelve la dirección de envío.
     *
     * @return dirección de envío
     */
    public String getDireccionEnvio() {
        return direccionEnvio;
    }

    /**
     * Devuelve la forma de envío.
     *
     * @return forma de envío
     */
    public FormaEnvio getFormaEnvio() {
        return formaEnvio;
    }

    /**
     * Devuelve una copia de la lista de líneas del pedido.
     *
     * @return líneas del pedido
     */
    public ArrayList<LineaPedido> getLineas() {
        return new ArrayList<LineaPedido>(lineas);
    }

    /**
     * Calcula el importe neto total (sin impuestos ni envío).
     *
     * @return importe neto en euros
     */
    public double getNeto() {
        double suma = 0;
        for (LineaPedido l : lineas) {
            suma += l.getNeto();
        }
        return suma;
    }

    /**
     * Calcula el total de impuestos del pedido.
     *
     * @return impuestos en euros
     */
    public double getImpuestos() {
        double suma = 0;
        for (LineaPedido l : lineas) {
            suma += l.getImpuestos();
        }
        return suma;
    }

    /**
     * Devuelve el coste del envío.
     *
     * @return coste del envío en euros
     */
    public double getCosteEnvio() {
        return formaEnvio.getCoste();
    }

    /**
     * Calcula el importe total (neto + impuestos + envío).
     *
     * @return importe total en euros
     */
    public double getTotal() {
        return getNeto() + getImpuestos() + getCosteEnvio();
    }

    /**
     * Devuelve el resumen completo del pedido. Si todavía no está
     * confirmado, muestra el número que tendrá al confirmarse.
     *
     * @return cadena con el resumen del pedido
     */
    @Override
    public String dameCadena() {
        int numeroMostrado = isConfirmado() ? numero : ultimoNumero + 1;
        String separador = "-----------------------------------\n";

        StringBuilder sb = new StringBuilder();
        sb.append("NUMERO DE PEDIDO: ").append(numeroMostrado).append("\n");
        sb.append("Usuario: ").append(cliente.getNombre()).append(" ")
          .append(cliente.getApellidos()).append("\n");
        sb.append(separador);
        sb.append("Opción de envío: ").append(formaEnvio.dameCadena()).append("\n");
        sb.append("Dirección de entrega: ").append(direccionEnvio).append("\n");
        sb.append("Forma de pago: ").append(metodoPago.dameCadena()).append("\n");
        sb.append(separador);
        sb.append("-- Listado de productos seleccionados\n");
        sb.append("  ").append(LineaPedido.cabecera()).append("\n");
        for (int i = 0; i < lineas.size(); i++) {
            sb.append(i + 1).append(" ").append(lineas.get(i).dameCadena()).append("\n");
        }
        sb.append(separador);
        sb.append(String.format("Importe Neto total: %.2f€%n", getNeto()));
        sb.append(String.format("Impuestos: %.2f€%n", getImpuestos()));
        sb.append(String.format("Gastos de envío: %.2f€%n", getCosteEnvio()));
        sb.append(String.format("IMPORTE TOTAL: %.2f€", getTotal()));
        return sb.toString();
    }
}