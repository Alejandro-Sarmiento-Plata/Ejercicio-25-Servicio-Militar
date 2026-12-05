package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Ejercicio extends Actividad {
    private String lugarEntrenamiento;
    private int cantidadMinimaPracticas;
    private String tipoEjercicio;
    private String nivelDificultad;
    private String areaCuerpo;
    private double imcIdeal;
    private List<Ejercicio> ejerciciosPrevios;
    private List<ParticipacionEjercicio> participaciones;

    public Ejercicio(String codigo, String nombre, String descripcion, String objetivos,
                     String areaAplicacion, LocalDate fechaProgramada, Soldado responsable,
                     String lugarEntrenamiento, int cantidadMinimaPracticas, String tipoEjercicio,
                     String nivelDificultad, String areaCuerpo, double imcIdeal) {
        super(codigo, nombre, descripcion, objetivos, areaAplicacion, fechaProgramada, responsable);
        this.lugarEntrenamiento = lugarEntrenamiento;
        this.cantidadMinimaPracticas = cantidadMinimaPracticas;
        this.tipoEjercicio = tipoEjercicio;
        this.nivelDificultad = nivelDificultad;
        this.areaCuerpo = areaCuerpo;
        this.imcIdeal = imcIdeal;
        this.ejerciciosPrevios = new ArrayList<>();
        this.participaciones = new ArrayList<>();
    }

    public void registrarParticipacion(ParticipacionEjercicio participacion) {
        this.participaciones.add(participacion);
    }

    public List<ParticipacionEjercicio> getParticipaciones() { return participaciones; }

    @Override
    public String toString() {
        return "Ejercicio (" + tipoEjercicio + ") " + super.toString() + " | Lugar: " + lugarEntrenamiento;
    }
}