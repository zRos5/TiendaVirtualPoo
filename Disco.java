package es.umh.poo.practica2.productos;

import java.util.ArrayList;

/**
 * Disco de música de la tienda. Guarda el artista o grupo y el género,
 * y tiene el tipo impositivo general del 21%.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public class Disco extends Producto {

    /** Título del disco. */
    private String titulo;

    /** Artista o grupo del disco. */
    private String artista;

    /** Género musical del disco. */
    private Genero genero;

    /**
     * Crea un disco con el impuesto general (21%).
     * La descripción del producto será el título del disco.
     *
     * @param codigo             código del producto
     * @param precioSinImpuestos precio sin impuestos
     * @param titulo             título del disco
     * @param artista            artista o grupo
     * @param genero             género musical
     */
    public Disco(String codigo, double precioSinImpuestos,
                 String titulo, String artista, Genero genero) {
        super(codigo, titulo, precioSinImpuestos);
        this.titulo = titulo;
        this.artista = artista;
        this.genero = genero;
    }

    /**
     * Devuelve el título.
     *
     * @return título del disco
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Devuelve el artista.
     *
     * @return artista o grupo del disco
     */
    public String getArtista() {
        return artista;
    }

    /**
     * Devuelve el género.
     *
     * @return género musical del disco
     */
    public Genero getGenero() {
        return genero;
    }

    /**
     * Devuelve los datos del disco añadiendo el artista y el género.
     *
     * @return cadena con los datos del disco
     */
    @Override
    public String dameCadena() {
        return super.dameCadena() + "  Artista: " + artista + "  Género: " + genero;
    }

    /**
     * Crea la lista de discos de la tienda.
     *
     * @return lista con los discos disponibles
     */
    public static ArrayList<Disco> obtenerElementos() {
        ArrayList<Disco> lista = new ArrayList<Disco>();
        lista.add(new Disco("DS01", 15, "Thriller", "Michael Jackson", Genero.POP));
        lista.add(new Disco("DS02", 14, "Back in Black", "AC/DC", Genero.ROCK));
        lista.add(new Disco("DS03", 12.5, "Canciones de la granja", "El Reino Infantil", Genero.INFANTIL));
        lista.add(new Disco("DS04", 16, "Random Access Memories", "Daft Punk", Genero.DANCE));
        lista.add(new Disco("DS05", 13, "Abbey Road", "The Beatles", Genero.ROCK));
        return lista;
    }
}