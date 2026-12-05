package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Actividad {
    private String codigo;
    private String nombre;
    private String descripcion;
    private String objetivos;
    private String areaAplicacion;
    private LocalDate fechaProgramada;
    private Soldado responsable;
    private List<Soldado> instructores;

    public Actividad(String codigo, String nombre, String descripcion, String objetivos,
                     String areaAplicacion, LocalDate fechaProgramada, Soldado responsable) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.objetivos = objetivos;
        this.areaAplicacion = areaAplicacion;
        this.fechaProgramada = fechaProgramada;
        this.responsable = responsable;
        this.instructores = new ArrayList<>();
    }

    public void agregarInstructor(Soldado instructor) {
        this.instructores.add(instructor);
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public LocalDate getFechaProgramada() { return fechaProgramada; }
    public Soldado getResponsable() { return responsable; }

    @Override
    public String toString() {
        return "[" + codigo + "] " + nombre + " (" + fechaProgramada + ") - Líder: " + responsable.getNombreCompleto();
    }
}