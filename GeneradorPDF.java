package es.umh.poo.practica2.pdf;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import es.umh.poo.practica2.pedidos.LineaPedido;
import es.umh.poo.practica2.pedidos.Pedido;

/**
 * Genera un PDF con el resumen de un pedido usando la librería iText 5.
 * Los ficheros se guardan en la carpeta data del proyecto con el
 * nombre pedido_NUMERO.pdf.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public class GeneradorPDF {

    /** Carpeta donde se guardan los PDF generados. */
    private static final String CARPETA = "data";

    /** Fuente del título principal. */
    private static final Font FUENTE_TITULO = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);

    /** Fuente de los subtítulos de cada apartado. */
    private static final Font FUENTE_SUBTITULO = new Font(Font.FontFamily.HELVETICA, 13, Font.BOLD);

    /** Fuente del texto normal. */
    private static final Font FUENTE_NORMAL = new Font(Font.FontFamily.HELVETICA, 11, Font.NORMAL);

    /** Fuente en negrita para las cabeceras de la tabla y el total. */
    private static final Font FUENTE_NEGRITA = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD);

    /**
     * Constructor privado: esta clase solo tiene métodos estáticos
     * y no debe instanciarse.
     */
    private GeneradorPDF() {
    }

    /**
     * Crea el PDF con el resumen del pedido en la carpeta data.
     *
     * @param pedido pedido ya confirmado
     * @return ruta del fichero PDF generado
     * @throws IOException si no se puede crear el fichero o el documento
     */
    public static String generarResumen(Pedido pedido) throws IOException {
        // Si la carpeta data no existe, se crea
        File carpeta = new File(CARPETA);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        String ruta = CARPETA + File.separator + "pedido_" + pedido.getNumero() + ".pdf";

        Document documento = new Document(PageSize.A4);
        try {
            PdfWriter.getInstance(documento, new FileOutputStream(ruta));
            documento.open();
            escribirCabecera(documento, pedido);
            escribirDatosEnvio(documento, pedido);
            escribirProductos(documento, pedido);
            escribirImportes(documento, pedido);
        } catch (DocumentException e) {
            // Se convierte en IOException para que TiendaVirtual no dependa de iText
            throw new IOException("Error al crear el PDF: " + e.getMessage(), e);
        } finally {
            if (documento.isOpen()) {
                documento.close();
            }
        }
        return ruta;
    }

    /**
     * Escribe el título, el número de pedido, la fecha y el cliente.
     *
     * @param documento documento PDF abierto
     * @param pedido    pedido del que se hace el resumen
     * @throws DocumentException si no se puede añadir el contenido
     */
    private static void escribirCabecera(Document documento, Pedido pedido) throws DocumentException {
        Paragraph titulo = new Paragraph("TIENDA VIRTUAL POO - Resumen del pedido", FUENTE_TITULO);
        titulo.setAlignment(Element.ALIGN_CENTER);
        titulo.setSpacingAfter(20);
        documento.add(titulo);

        String fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        documento.add(new Paragraph("Número de pedido: " + pedido.getNumero(), FUENTE_NEGRITA));
        documento.add(new Paragraph("Fecha: " + fecha, FUENTE_NORMAL));
        documento.add(new Paragraph("Cliente: " + pedido.getCliente().getNombre() + " "
                + pedido.getCliente().getApellidos(), FUENTE_NORMAL));
        documento.add(new Paragraph("Correo: " + pedido.getCliente().getCorreo(), FUENTE_NORMAL));
    }

    /**
     * Escribe la forma de envío, la dirección de entrega y la forma de pago.
     *
     * @param documento documento PDF abierto
     * @param pedido    pedido del que se hace el resumen
     * @throws DocumentException si no se puede añadir el contenido
     */
    private static void escribirDatosEnvio(Document documento, Pedido pedido) throws DocumentException {
        Paragraph subtitulo = new Paragraph("Envío y pago", FUENTE_SUBTITULO);
        subtitulo.setSpacingBefore(15);
        subtitulo.setSpacingAfter(5);
        documento.add(subtitulo);

        documento.add(new Paragraph("Opción de envío: " + pedido.getFormaEnvio().dameCadena(), FUENTE_NORMAL));
        documento.add(new Paragraph("Dirección de entrega: " + pedido.getDireccionEnvio(), FUENTE_NORMAL));
        documento.add(new Paragraph("Forma de pago: " + pedido.getMetodoPago().dameCadena(), FUENTE_NORMAL));
    }

    /**
     * Escribe la tabla con los productos del pedido.
     *
     * @param documento documento PDF abierto
     * @param pedido    pedido del que se hace el resumen
     * @throws DocumentException si no se puede añadir el contenido
     */
    private static void escribirProductos(Document documento, Pedido pedido) throws DocumentException {
        Paragraph subtitulo = new Paragraph("Productos", FUENTE_SUBTITULO);
        subtitulo.setSpacingBefore(15);
        subtitulo.setSpacingAfter(10);
        documento.add(subtitulo);

        // Tabla de 6 columnas que ocupa todo el ancho de la página
        PdfPTable tabla = new PdfPTable(6);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[] { 1.2f, 3.5f, 1.5f, 1f, 1.5f, 1.5f });

        String[] cabeceras = { "CÓDIGO", "DESCRIPCIÓN", "P. NETO", "CANT.", "IMPUESTO", "TOTAL" };
        for (String cabecera : cabeceras) {
            PdfPCell celda = new PdfPCell(new Phrase(cabecera, FUENTE_NEGRITA));
            celda.setBackgroundColor(BaseColor.LIGHT_GRAY);
            celda.setHorizontalAlignment(Element.ALIGN_CENTER);
            tabla.addCell(celda);
        }

        ArrayList<LineaPedido> lineas = pedido.getLineas();
        for (LineaPedido linea : lineas) {
            tabla.addCell(celdaTexto(linea.getProducto().getCodigo()));
            tabla.addCell(celdaTexto(linea.getProducto().getDescripcion()));
            tabla.addCell(celdaImporte(linea.getProducto().getPrecioSinImpuestos()));
            tabla.addCell(celdaTexto(String.valueOf(linea.getCantidad())));
            tabla.addCell(celdaImporte(linea.getImpuestos()));
            tabla.addCell(celdaImporte(linea.getTotal()));
        }
        documento.add(tabla);
    }

    /**
     * Escribe los importes del pedido: neto, impuestos, envío y total.
     *
     * @param documento documento PDF abierto
     * @param pedido    pedido del que se hace el resumen
     * @throws DocumentException si no se puede añadir el contenido
     */
    private static void escribirImportes(Document documento, Pedido pedido) throws DocumentException {
        Paragraph importes = new Paragraph();
        importes.setSpacingBefore(15);
        importes.setAlignment(Element.ALIGN_RIGHT);
        importes.add(new Phrase("Importe neto total: " + formatearImporte(pedido.getNeto()) + "\n", FUENTE_NORMAL));
        importes.add(new Phrase("Impuestos: " + formatearImporte(pedido.getImpuestos()) + "\n", FUENTE_NORMAL));
        importes.add(new Phrase("Gastos de envío: " + formatearImporte(pedido.getCosteEnvio()) + "\n", FUENTE_NORMAL));
        importes.add(new Phrase("IMPORTE TOTAL: " + formatearImporte(pedido.getTotal()), FUENTE_TITULO));
        documento.add(importes);

        Paragraph despedida = new Paragraph("Gracias por su compra. ¡Esperamos verle pronto en nuestra tienda!",
                FUENTE_NORMAL);
        despedida.setSpacingBefore(30);
        despedida.setAlignment(Element.ALIGN_CENTER);
        documento.add(despedida);
    }

    /**
     * Crea una celda de la tabla con texto alineado a la izquierda.
     *
     * @param texto texto de la celda
     * @return la celda creada
     */
    private static PdfPCell celdaTexto(String texto) {
        return new PdfPCell(new Phrase(texto, FUENTE_NORMAL));
    }

    /**
     * Crea una celda de la tabla con un importe alineado a la derecha.
     *
     * @param importe importe en euros
     * @return la celda creada
     */
    private static PdfPCell celdaImporte(double importe) {
        PdfPCell celda = new PdfPCell(new Phrase(formatearImporte(importe), FUENTE_NORMAL));
        celda.setHorizontalAlignment(Element.ALIGN_RIGHT);
        return celda;
    }

    /**
     * Da formato a un importe con dos decimales y el símbolo del euro.
     *
     * @param importe importe en euros
     * @return importe con formato, por ejemplo "12,48 €"
     */
    private static String formatearImporte(double importe) {
        return String.format("%.2f €", importe);
    }
}