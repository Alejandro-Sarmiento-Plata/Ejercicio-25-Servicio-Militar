package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Labor {
    private String codigo;
    private String nombre;
    private String descripcion;
    private List<Funcion> funciones;

    public Labor(String codigo, String nombre, String descripcion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.funciones = new ArrayList<>();
    }

    public void agregarFuncion(Funcion funcion) {
        this.funciones.add(funcion);
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public List<Funcion> getFunciones() { return funciones; }

    @Override
    public String toString() {
        return "Labor [" + codigo + " - " + nombre + "]";
    }
}