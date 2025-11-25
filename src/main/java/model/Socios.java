package model;

public class Socios {
    private int id;
    private String nombre;
    private String apellido;
    private int edad;
    private int telefono;

    /* Constructor para crear un usuario */
    public Socios(String nombre, String apellido, int edad, int telefono) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.telefono = telefono;
    }

    /* Constructor para traer un usuario */
    public Socios(int id, String nombre, String apellido, int edad, int telefono) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
        return edad;
    }

    public int getTelefono() {
        return telefono;
    }

}
