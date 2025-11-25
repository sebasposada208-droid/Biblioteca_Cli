package model;

import java.util.Scanner;

public class Libros {
    private String isbn;
    private String titulo;
    private int autor_id;
    private int año_publicacion;
    private int cantidad_total;
    private int cantidad_disponible;

    public Socios(String isbn, String titulo, int autor_id, int año_publicacion, int cantidad_total, int cantidad_disponible ) {
        this.isbn= isbn;
        this.titulo= titulo;
        this.autor_id= autor_id;
        this.año_publicacion= año_publicacion;
        this.cantidad_total= cantidad_total;
        this.cantidad_disponible= cantidad_disponible;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn() {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo() {
        this.titulo = titulo;
    }

    public int getAutor_id() {
        return autor_id;
    }

    public void setAutor_id() {
        this.autor_id = autor_id;
    }

    public String getAño_publicacion() {
        return año_publicacion;
    }

    public void setAño_publicacion() {
        this.año_publicacion = año_publicacion;
    }

    public String getCantidad_total() {
        return cantidad_total;
    }

    public void setCantidad_total() {
        this.cantidad_total = cantidad_total;
    }

    public String getCantidad_disponible() {
        return cantidad_disponible;
    }

    public void setCantidad_disponible() {
        this.cantidad_disponible = cantidad_disponible;
    }

    public static Libro crearLibro(Autor autor) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el isbn del libro");
        String isbn = scanner.nextLine();
        System.out.println("Ingrese el titulo del libro");
        String titulo = scanner.nextLine();
        System.out.println("Ingrese el año de publicacion del libro");
        int año_publi = scanner.nextLine();
        System.out.println("Ingrese la cantidad total del libro");
        int cantidad_tot = scanner.nextLine();
        System.out.println("Ingrese la cantidad disponible del libro");
        int cantidad_dis = scanner.nextLine();
        Libro libro = new Libro(isbn, titulo, autor.getId(), año, cantidad_tot, cantidad_dis);
        return libro;
    }

}
