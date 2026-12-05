package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.util.ArrayList;
import java.util.List;

public class CuerpoMilitar {
    private String codigo;
    private String nombre;
    private String descripcion;
    private Soldado comandante;
    private List<UnidadMilitar> unidades;
    private List<Rango> rangos;

    public CuerpoMilitar(String codigo, String nombre, String descripcion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.unidades = new ArrayList<>();
        this.rangos = new ArrayList<>();
    }

    public void agregarUnidad(UnidadMilitar unidad) {
        this.unidades.add(unidad);
    }

    public void agregarRango(Rango rango) {
        this.rangos.add(rango);
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Soldado getComandante() { return comandante; }
    public void setComandante(Soldado comandante) { this.comandante = comandante; }
    public List<UnidadMilitar> getUnidades() { return unidades; }
    public List<Rango> getRangos() { return rangos; }

    @Override
    public String toString() {
        return "CuerpoMilitar [" + codigo + " - " + nombre + "]";
    }
}