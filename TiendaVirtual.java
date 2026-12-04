package es.umh.poo.practica2.app;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

import es.umh.poo.practica2.clientes.Cliente;
import es.umh.poo.practica2.clientes.ClienteOcasional;
import es.umh.poo.practica2.clientes.UsuarioRegistrado;
import es.umh.poo.practica2.pagos.MetodoPago;
import es.umh.poo.practica2.pagos.PayPal;
import es.umh.poo.practica2.pagos.TarjetaCredito;
import es.umh.poo.practica2.pagos.TipoTarjeta;
import es.umh.poo.practica2.pdf.GeneradorPDF;
import es.umh.poo.practica2.pedidos.FormaEnvio;
import es.umh.poo.practica2.pedidos.LineaPedido;
import es.umh.poo.practica2.pedidos.Pedido;
import es.umh.poo.practica2.productos.Alimentacion;
import es.umh.poo.practica2.productos.Disco;
import es.umh.poo.practica2.productos.Libro;
import es.umh.poo.practica2.productos.Producto;

/**
 * Clase que gestiona los menús y el flujo de la tienda virtual:
 * identificación del usuario, búsqueda de productos, carrito
 * y formalización de la compra.
 * <p>
 * Aplica el patrón <b>Singleton</b>: solo puede existir una tienda en
 * todo el programa y se obtiene con {@link #getInstancia()}.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public class TiendaVirtual {

    /** Única instancia de la tienda (patrón Singleton). */
    private static TiendaVirtual instancia;

    /** Línea separadora de los menús. */
    private static final String SEPARADOR = "-----------------------------------";

    /** Formato de las fechas que introduce el usuario. */
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /** Lector del teclado. */
    private Scanner teclado;

    /** Usuarios registrados de la tienda. */
    private ArrayList<UsuarioRegistrado> usuarios;

    /** Cliente que está usando la tienda (null si es un invitado sin datos). */
    private Cliente clienteActual;

    /** Productos seleccionados por el cliente. */
    private ArrayList<LineaPedido> carrito;

    /** Productos de alimentación disponibles. */
    private ArrayList<Alimentacion> alimentos;

    /** Libros disponibles. */
    private ArrayList<Libro> libros;

    /** Discos disponibles. */
    private ArrayList<Disco> discos;

    /**
     * Constructor privado: solo se puede crear la tienda
     * desde {@link #getInstancia()}.
     */
    private TiendaVirtual() {
        this.teclado = new Scanner(System.in);
        this.usuarios = UsuarioRegistrado.obtenerElementos();
        this.clienteActual = null;
        this.carrito = new ArrayList<LineaPedido>();
        this.alimentos = Alimentacion.obtenerElementos();
        this.libros = Libro.obtenerElementos();
        this.discos = Disco.obtenerElementos();
    }

    /**
     * Devuelve la única instancia de la tienda, creándola
     * la primera vez que se llama.
     *
     * @return la instancia de la tienda virtual
     */
    public static TiendaVirtual getInstancia() {
        if (instancia == null) {
            instancia = new TiendaVirtual();
        }
        return instancia;
    }

    /**
     * Arranca la tienda: muestra el menú inicial hasta que el usuario salga.
     */
    public void iniciar() {
        System.out.println("/*********************************************/");
        System.out.println("/********** TIENDA VIRTUAL POO ***************/");
        System.out.println("/*********************************************/");

        boolean salir = false;
        while (!salir) {
            System.out.println(SEPARADOR);
            System.out.println("    (R) Usuario registrado");
            System.out.println("    (A) Alta de usuario");
            System.out.println("    (I) Usuario invitado");
            System.out.println("    (S) Salir: Saldrá del programa");
            System.out.println(SEPARADOR);
            String opcion = leerTexto("Seleccione una opción: ").toUpperCase();

            switch (opcion) {
                case "R":
                    if (loginUsuario()) {
                        salir = menuPrincipal();
                    }
                    break;
                case "A":
                    if (altaUsuario()) {
                        salir = menuPrincipal();
                    }
                    break;
                case "I":
                    clienteActual = null; // los datos se piden al formalizar la compra
                    System.out.println(SEPARADOR);
                    System.out.println("Bienvenido, está comprando como invitado");
                    salir = menuPrincipal();
                    break;
                case "S":
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        System.out.println("Gracias por visitar la Tienda Virtual POO. ¡Hasta pronto!");
    }

    // ------------------------------------------------------------------
    // Identificación del usuario
    // ------------------------------------------------------------------

    /**
     * Pide correo y contraseña y valida el acceso del usuario.
     *
     * @return true si el usuario se ha identificado correctamente
     */
    private boolean loginUsuario() {
        String correo = leerTexto("Introduzca el correo: ");
        String password = leerTexto("Password: ");

        for (UsuarioRegistrado u : usuarios) {
            if (u.getCorreo().equalsIgnoreCase(correo) && u.validarPassword(password)) {
                clienteActual = u;
                System.out.println(SEPARADOR);
                System.out.println("Bienvenido de nuevo: " + u.getNombre() + " - " + u.getApellidos());
                return true;
            }
        }
        System.out.println("Correo o contraseña incorrectos.");
        return false;
    }

    /**
     * Pide los datos de un nuevo usuario y lo da de alta.
     *
     * @return true si el alta se ha completado correctamente
     */
    private boolean altaUsuario() {
        String correo = leerTexto("Correo: ");
        for (UsuarioRegistrado u : usuarios) {
            if (u.getCorreo().equalsIgnoreCase(correo)) {
                System.out.println("Ya existe un usuario con ese correo.");
                return false;
            }
        }

        String password = leerTexto("Password: ");
        String nombre = leerTexto("Nombre: ");
        String apellidos = leerTexto("Apellidos: ");
        String direccion = leerTexto("Dirección: ");
        String textoFecha = leerTexto("Fecha de nacimiento (dd/mm/aaaa): ");

        try {
            LocalDate fecha = LocalDate.parse(textoFecha, FORMATO_FECHA);
            UsuarioRegistrado nuevo = new UsuarioRegistrado(correo, password, nombre,
                    apellidos, direccion, fecha);
            usuarios.add(nuevo);
            clienteActual = nuevo;
            System.out.println(SEPARADOR);
            System.out.println("Usuario registrado correctamente. Bienvenido: "
                    + nuevo.getNombre() + " " + nuevo.getApellidos());
            return true;
        } catch (DateTimeParseException e) {
            System.out.println("Fecha no válida. Alta cancelada.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + ". Alta cancelada.");
        }
        return false;
    }

    // ------------------------------------------------------------------
    // Menú principal, búsqueda y carrito
    // ------------------------------------------------------------------

    /**
     * Menú principal: buscar productos, ver el carrito,
     * volver al menú inicial o salir del programa.
     *
     * @return true si el usuario quiere salir del programa
     */
    private boolean menuPrincipal() {
        carrito.clear(); // cada sesión empieza con el carrito vacío

        while (true) {
            System.out.println(SEPARADOR);
            System.out.println("    (L) Listar productos seleccionados");
            System.out.println("    (B) Buscar producto");
            System.out.println("    (V) Volver al menú anterior (cerrar sesión)");
            System.out.println("    (S) Salir: Saldrá del programa");
            System.out.println(SEPARADOR);
            String opcion = leerTexto("Seleccione una opción: ").toUpperCase();

            switch (opcion) {
                case "L":
                    menuCarrito();
                    break;
                case "B":
                    menuCategorias();
                    break;
                case "V":
                    cerrarSesion();
                    return false;
                case "S":
                    cerrarSesion();
                    return true;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    /**
     * Olvida el cliente actual y vacía el carrito.
     */
    private void cerrarSesion() {
        clienteActual = null;
        carrito.clear();
    }

    /**
     * Menú de categorías de producto.
     */
    private void menuCategorias() {
        while (true) {
            System.out.println(SEPARADOR);
            System.out.println("-- Listado de categorías");
            System.out.println(SEPARADOR);
            System.out.println("    (A) Alimentación");
            System.out.println("    (L) Libros");
            System.out.println("    (D) Discos");
            System.out.println("    (V) Volver al menú anterior");
            System.out.println(SEPARADOR);
            String opcion = leerTexto("Seleccione una opción: ").toUpperCase();

            switch (opcion) {
                case "A":
                    mostrarProductos("Productos de Alimentación", new ArrayList<Producto>(alimentos));
                    break;
                case "L":
                    mostrarProductos("Libros", new ArrayList<Producto>(libros));
                    break;
                case "D":
                    mostrarProductos("Discos", new ArrayList<Producto>(discos));
                    break;
                case "V":
                    return;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    /**
     * Lista los productos de una categoría y permite agregarlos al carrito.
     * Gracias al polimorfismo, cada producto se muestra con su propio
     * dameCadena() (fecha de caducidad, autores o artista).
     *
     * @param titulo    título de la categoría
     * @param productos productos de la categoría
     */
    private void mostrarProductos(String titulo, ArrayList<Producto> productos) {
        while (true) {
            System.out.println(SEPARADOR);
            System.out.println("-- " + titulo);
            System.out.println(SEPARADOR);
            System.out.println(String.format("   %-8s %-25s %9s %9s %9s",
                    "CODIGO", "DESCRIPCION", "P. NETO", "IMPUESTO", "TOTAL"));
            for (int i = 0; i < productos.size(); i++) {
                System.out.println(String.format("%-2d %s", i + 1, productos.get(i).dameCadena()));
            }
            System.out.println(SEPARADOR);
            System.out.println("Acciones:");
            System.out.println("    (A) Agregar producto a pedido");
            System.out.println("    (V) Volver al menú anterior");
            String opcion = leerTexto("Seleccione una opción: ").toUpperCase();

            switch (opcion) {
                case "A":
                    agregarAlCarrito(productos);
                    return; // vuelve al listado de categorías, como en el ejemplo
                case "V":
                    return;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    /**
     * Pide la línea y las unidades y añade productos al carrito
     * hasta que el usuario no quiera añadir más.
     *
     * @param productos productos entre los que se elige
     */
    private void agregarAlCarrito(ArrayList<Producto> productos) {
        boolean otro = true;
        while (otro) {
            int linea = leerEntero("Indique la línea del pedido: ");
            if (linea < 1 || linea > productos.size()) {
                System.out.println("Línea no válida.");
            } else {
                int unidades = leerEntero("¿Cuantas unidades desea?: ");
                try {
                    anadirLinea(productos.get(linea - 1), unidades);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
            otro = leerTexto("¿Desea agregar otro producto? (S/N): ").equalsIgnoreCase("S");
        }
    }

    /**
     * Añade un producto al carrito. Si ya estaba, suma las unidades.
     *
     * @param producto producto a añadir
     * @param unidades número de unidades
     * @throws IllegalArgumentException si las unidades son menores que 1
     */
    private void anadirLinea(Producto producto, int unidades) {
        for (LineaPedido l : carrito) {
            if (l.getProducto() == producto) {
                l.sumarCantidad(unidades);
                return;
            }
        }
        carrito.add(new LineaPedido(producto, unidades));
    }

    /**
     * Muestra el carrito y permite formalizar la compra, vaciarlo o volver.
     */
    private void menuCarrito() {
        while (true) {
            System.out.println(SEPARADOR);
            System.out.println("-- Listado de productos seleccionados");
            System.out.println(SEPARADOR);

            if (carrito.isEmpty()) {
                System.out.println("No hay productos seleccionados.");
                return;
            }

            System.out.println("   " + LineaPedido.cabecera());
            double total = 0;
            for (int i = 0; i < carrito.size(); i++) {
                System.out.println(String.format("%-2d %s", i + 1, carrito.get(i).dameCadena()));
                total += carrito.get(i).getTotal();
            }
            System.out.println(SEPARADOR);
            System.out.println(String.format("IMPORTE TOTAL: %.2f€", total));
            System.out.println(SEPARADOR);
            System.out.println("Acciones:");
            System.out.println("    (F) Formalizar compra");
            System.out.println("    (R) Vaciar los productos seleccionados.");
            System.out.println("    (V) Volver al menú anterior.");
            String opcion = leerTexto("Seleccione una opción: ").toUpperCase();

            switch (opcion) {
                case "F":
                    formalizarCompra();
                    break;
                case "R":
                    carrito.clear();
                    System.out.println("Se han vaciado los productos seleccionados.");
                    return;
                case "V":
                    return;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    // ------------------------------------------------------------------
    // Formalizar compra
    // ------------------------------------------------------------------

    /**
     * Guía al usuario por los 4 pasos de la compra. Con la opción V
     * se retrocede un paso; en el paso 1 se vuelve al carrito.
     */
    private void formalizarCompra() {
        // Un invitado debe dar sus datos mínimos antes de comprar
        if (clienteActual == null && !pedirDatosInvitado()) {
            return;
        }

        System.out.println(SEPARADOR);
        System.out.println("A continuación, le guiaremos en el proceso de compra del pedido,"
                + " para ello pasará por los siguientes pasos:");
        System.out.println("    Paso1. Opción de envío");
        System.out.println("    Paso2. Dirección de envío");
        System.out.println("    Paso3. Forma de pago");
        System.out.println("    Paso4. Resumen y confirmación");

        FormaEnvio envio = null;
        String direccion = null;
        MetodoPago pago = null;

        int paso = 1;
        while (paso >= 1 && paso <= 4) {
            switch (paso) {
                case 1:
                    envio = elegirEnvio();
                    paso = (envio == null) ? 0 : 2;
                    break;
                case 2:
                    direccion = elegirDireccion();
                    paso = (direccion == null) ? 1 : 3;
                    break;
                case 3:
                    pago = elegirPago();
                    paso = (pago == null) ? 2 : 4;
                    break;
                case 4:
                    paso = resumenYConfirmacion(envio, direccion, pago);
                    break;
                default:
                    paso = 0;
            }
        }
    }

    /**
     * Pide los datos mínimos de un invitado y crea un cliente ocasional.
     *
     * @return true si los datos son válidos
     */
    private boolean pedirDatosInvitado() {
        System.out.println(SEPARADOR);
        System.out.println("Para continuar necesitamos sus datos:");
        String correo = leerTexto("Correo electrónico: ");
        String nombre = leerTexto("Nombre: ");
        String apellidos = leerTexto("Apellidos: ");
        String direccion = leerTexto("Dirección: ");

        try {
            clienteActual = new ClienteOcasional(correo, nombre, apellidos, direccion);
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    /**
     * Paso 1: elegir la forma de envío.
     *
     * @return la forma elegida, o null si el usuario vuelve atrás
     */
    private FormaEnvio elegirEnvio() {
        FormaEnvio[] opciones = FormaEnvio.values();
        while (true) {
            System.out.println(SEPARADOR);
            System.out.println("Paso1. Opciones de envío:");
            for (int i = 0; i < opciones.length; i++) {
                System.out.println("    (" + (i + 1) + ") " + opciones[i].dameCadena());
            }
            System.out.println("    (V) Volver al menú anterior.");
            String opcion = leerTexto("Seleccione una opción: ").toUpperCase();

            if (opcion.equals("V")) {
                return null;
            }
            int n = convertirEntero(opcion);
            if (n >= 1 && n <= opciones.length) {
                return opciones[n - 1];
            }
            System.out.println("Opción no válida.");
        }
    }

    /**
     * Paso 2: elegir una dirección guardada o escribir una nueva.
     *
     * @return la dirección, o null si el usuario vuelve atrás
     */
    private String elegirDireccion() {
        ArrayList<String> direcciones = new ArrayList<String>();
        if (clienteActual instanceof UsuarioRegistrado) {
            direcciones.addAll(((UsuarioRegistrado) clienteActual).getDireccionesEnvio());
        } else {
            direcciones.add(clienteActual.getDireccion());
        }

        while (true) {
            System.out.println(SEPARADOR);
            System.out.println("Paso 1 >> Paso2. Dirección de envío");
            System.out.println(SEPARADOR);
            for (int i = 0; i < direcciones.size(); i++) {
                System.out.println("    (" + (i + 1) + ") " + direcciones.get(i));
            }
            System.out.println("    (N) Introducir una dirección nueva");
            System.out.println("    (V) Volver al menú anterior.");
            String opcion = leerTexto("Seleccione una opción: ").toUpperCase();

            if (opcion.equals("V")) {
                return null;
            }
            if (opcion.equals("N")) {
                String nueva = leerTexto("Introduzca la dirección de envío: ");
                if (!nueva.isEmpty()) {
                    return nueva;
                }
                System.out.println("La dirección no puede estar vacía.");
            } else {
                int n = convertirEntero(opcion);
                if (n >= 1 && n <= direcciones.size()) {
                    return direcciones.get(n - 1);
                }
                System.out.println("Opción no válida.");
            }
        }
    }

    /**
     * Paso 3: elegir una forma de pago guardada o crear una nueva.
     *
     * @return el método de pago, o null si el usuario vuelve atrás
     */
    private MetodoPago elegirPago() {
        ArrayList<MetodoPago> guardados = new ArrayList<MetodoPago>();
        if (clienteActual instanceof UsuarioRegistrado) {
            guardados.addAll(((UsuarioRegistrado) clienteActual).getFormasPago());
        }

        while (true) {
            System.out.println(SEPARADOR);
            System.out.println("Paso 1 >> Paso2 >> Paso3. Forma de pago");
            System.out.println(SEPARADOR);
            for (int i = 0; i < guardados.size(); i++) {
                System.out.println("    (" + (i + 1) + ") Usar guardada: " + guardados.get(i).dameCadena());
            }
            System.out.println("    (P) Paypal");
            System.out.println("    (T) Tarjeta de crédito");
            System.out.println("    (V) Volver al menú anterior.");
            String opcion = leerTexto("Seleccione una opción: ").toUpperCase();

            MetodoPago elegido = null;
            switch (opcion) {
                case "V":
                    return null;
                case "P":
                    elegido = crearPayPal();
                    break;
                case "T":
                    elegido = crearTarjeta();
                    break;
                default:
                    int n = convertirEntero(opcion);
                    if (n >= 1 && n <= guardados.size()) {
                        elegido = guardados.get(n - 1);
                    } else {
                        System.out.println("Opción no válida.");
                    }
            }
            if (elegido != null) {
                return elegido;
            }
        }
    }

    /**
     * Pide los datos de una cuenta PayPal.
     *
     * @return el método de pago, o null si los datos no son válidos
     */
    private MetodoPago crearPayPal() {
        String usuario = leerTexto("Usuario paypal: ");
        String textoFecha = leerTexto("Fecha de alta (dd/mm/aaaa): ");
        try {
            return new PayPal(usuario, LocalDate.parse(textoFecha, FORMATO_FECHA));
        } catch (DateTimeParseException e) {
            System.out.println("Fecha no válida.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    /**
     * Pide los datos de una tarjeta de crédito.
     *
     * @return el método de pago, o null si los datos no son válidos
     */
    private MetodoPago crearTarjeta() {
        TipoTarjeta[] tipos = TipoTarjeta.values();
        for (int i = 0; i < tipos.length; i++) {
            System.out.println("    (" + (i + 1) + ") " + tipos[i]);
        }
        int t = leerEntero("Tipo de tarjeta: ");
        if (t < 1 || t > tipos.length) {
            System.out.println("Tipo no válido.");
            return null;
        }
        String numero = leerTexto("Número de tarjeta (0000 0000 0000 0000): ");
        String caducidad = leerTexto("Fecha de caducidad (MM/aa): ");
        String cvc = leerTexto("CVC: ");
        String titular = leerTexto("Titular: ");

        try {
            return new TarjetaCredito(tipos[t - 1], numero, caducidad, cvc, titular);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }

    /**
     * Paso 4: muestra el resumen del pedido y pide confirmación.
     * El número de pedido solo se asigna si el usuario lo realiza.
     *
     * @param envio     forma de envío elegida
     * @param direccion dirección de envío elegida
     * @param pago      forma de pago elegida
     * @return el siguiente paso: 3 para volver atrás o 5 para terminar
     */
    private int resumenYConfirmacion(FormaEnvio envio, String direccion, MetodoPago pago) {
        Pedido pedido = new Pedido(clienteActual, pago, direccion, envio, carrito);

        while (true) {
            System.out.println(SEPARADOR);
            System.out.println("Paso 1 >> Paso2 >> Paso3 >> Paso4. Resumen y confirmación");
            System.out.println(SEPARADOR);
            System.out.println(pedido.dameCadena());
            System.out.println(SEPARADOR);
            System.out.println("Paso4. Resumen y confirmación:");
            System.out.println("    (R) Realizar pedido");
            System.out.println("    (D) Descartar pedido");
            System.out.println("    (V) Volver al menú anterior.");
            String opcion = leerTexto("Seleccione una opción: ").toUpperCase();

            switch (opcion) {
                case "R":
                    pedido.confirmar();
                    if (clienteActual instanceof UsuarioRegistrado) {
                        UsuarioRegistrado u = (UsuarioRegistrado) clienteActual;
                        u.agregarPedido(pedido);
                        u.agregarDireccionEnvio(direccion);
                        u.agregarFormaPago(pago);
                    }
                    carrito.clear();
                    System.out.println("PEDIDO REALIZADO CORRECTAMENTE, ESPERAMOS VERLE PRONTO EN NUESTRA TIENDA :)");
                    generarPDF(pedido);
                    return 5;
                case "D":
                    System.out.println("Pedido descartado. Sus productos siguen en el carrito.");
                    return 5;
                case "V":
                    return 3;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    /**
     * Genera el PDF con el resumen del pedido (ampliación con iText).
     * Si falla, se avisa al usuario, pero el pedido sigue realizado.
     *
     * @param pedido pedido confirmado
     */
    private void generarPDF(Pedido pedido) {
        try {
            String ruta = GeneradorPDF.generarResumen(pedido);
            System.out.println("Se ha generado el resumen del pedido en: " + ruta);
        } catch (IOException e) {
            System.out.println("No se ha podido generar el PDF del pedido: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------
    // Utilidades de lectura
    // ------------------------------------------------------------------

    /**
     * Muestra un mensaje y lee una línea de texto del teclado.
     *
     * @param mensaje texto que se muestra antes de leer
     * @return la línea leída, sin espacios al principio ni al final
     */
    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine().trim();
    }

    /**
     * Muestra un mensaje y lee un número entero.
     *
     * @param mensaje texto que se muestra antes de leer
     * @return el número leído, o -1 si no es un entero válido
     */
    private int leerEntero(String mensaje) {
        int n = convertirEntero(leerTexto(mensaje));
        if (n == -1) {
            System.out.println("Debe introducir un número entero positivo.");
        }
        return n;
    }

    /**
     * Convierte un texto en número entero controlando el error.
     *
     * @param texto texto a convertir
     * @return el número, o -1 si el texto no es un entero válido
     */
    private int convertirEntero(String texto) {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}