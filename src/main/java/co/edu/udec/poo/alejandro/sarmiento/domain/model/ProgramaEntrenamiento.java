package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.util.ArrayList;
import java.util.List;

public class ProgramaEntrenamiento {
    private String codigo;
    private String nombre;
    private String descripcion;
    private List<Actividad> actividades;

    public ProgramaEntrenamiento(String codigo, String nombre, String descripcion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.actividades = new ArrayList<>();
    }

    public void agregarActividad(Actividad actividad) {
        this.actividades.add(actividad);
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public List<Actividad> getActividades() { return actividades; }

    @Override
    public String toString() {
        return "Programa [" + codigo + " - " + nombre + " | Actividades: " + actividades.size() + "]";
    }
}