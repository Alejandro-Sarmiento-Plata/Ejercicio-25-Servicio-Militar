package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.time.LocalDate;

public class ActividadFormacion extends Actividad {
    private String tematica;
    private String bibliografia;
    private String objetivosAprendizaje;
    private String competencias;

    public ActividadFormacion(String codigo, String nombre, String descripcion, String objetivos,
                              String areaAplicacion, LocalDate fechaProgramada, Soldado responsable,
                              String tematica, String bibliografia, String objetivosAprendizaje, String competencias) {
        super(codigo, nombre, descripcion, objetivos, areaAplicacion, fechaProgramada, responsable);
        this.tematica = tematica;
        this.bibliografia = bibliografia;
        this.objetivosAprendizaje = objetivosAprendizaje;
        this.competencias = competencias;
    }

    @Override
    public String toString() {
        return "Formación " + super.toString() + " | Temática: " + tematica;
    }
}