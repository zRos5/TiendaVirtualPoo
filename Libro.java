package es.umh.poo.practica2.productos;

import java.util.ArrayList;

/**
 * Libro de la tienda. Guarda ISBN, título, autores y editorial,
 * y tiene un tipo impositivo fijo del 10%.
 *
 * @author Sergio Ros León
 * @version 1.0
 */
public class Libro extends Producto {

    /** Porcentaje de impuesto de los libros. */
    private static final double IMPUESTO_LIBRO = 10.0;

    /** Código ISBN del libro. */
    private String isbn;

    /** Título del libro. */
    private String titulo;

    /** Autor o autores del libro. */
    private String autores;

    /** Editorial del libro. */
    private String editorial;

    /**
     * Crea un libro con impuesto del 10%.
     * La descripción del producto será el título del libro.
     *
     * @param codigo             código del producto
     * @param precioSinImpuestos precio sin impuestos
     * @param isbn               código ISBN
     * @param titulo             título del libro
     * @param autores            autor o autores
     * @param editorial          editorial
     */
    public Libro(String codigo, double precioSinImpuestos, String isbn,
                 String titulo, String autores, String editorial) {
        super(codigo, titulo, precioSinImpuestos, IMPUESTO_LIBRO);
        this.isbn = isbn;
        this.titulo = titulo;
        this.autores = autores;
        this.editorial = editorial;
    }

    /**
     * Devuelve el ISBN.
     *
     * @return código ISBN del libro
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Devuelve el título.
     *
     * @return título del libro
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Devuelve los autores.
     *
     * @return autor o autores del libro
     */
    public String getAutores() {
        return autores;
    }

    /**
     * Devuelve la editorial.
     *
     * @return editorial del libro
     */
    public String getEditorial() {
        return editorial;
    }

    /**
     * Devuelve los datos del libro añadiendo los autores.
     *
     * @return cadena con los datos del libro
     */
    @Override
    public String dameCadena() {
        return super.dameCadena() + "  Autor/es: " + autores;
    }

    /**
     * Crea la lista de libros de la tienda.
     *
     * @return lista con los libros disponibles
     */
    public static ArrayList<Libro> obtenerElementos() {
        ArrayList<Libro> lista = new ArrayList<Libro>();
        lista.add(new Libro("LB01", 20, "978-84-376-0494-7", "Cien años de soledad", "Gabriel García Márquez", "Sudamericana"));
        lista.add(new Libro("LB02", 15, "978-84-204-8052-1", "El Quijote", "Miguel de Cervantes", "Alfaguara"));
        lista.add(new Libro("LB03", 18.5, "978-84-663-1234-5", "La sombra del viento", "Carlos Ruiz Zafón", "Planeta"));
        lista.add(new Libro("LB04", 12, "978-84-206-3402-1", "1984", "George Orwell", "Debolsillo"));
        lista.add(new Libro("LB05", 22.9, "978-84-339-7335-6", "Patria", "Fernando Aramburu", "Tusquets"));
        return lista;
    }
}