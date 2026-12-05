package co.edu.udec.poo.alejandro.sarmiento.domain.model;

public class Funcion {
    private String codigo;
    private String nombre;
    private String descripcion;
    private String procedimientos;

    public Funcion(String codigo, String nombre, String descripcion, String procedimientos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.procedimientos = procedimientos;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return "Funcion [" + codigo + " - " + nombre + "]";
    }
}