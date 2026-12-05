package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.time.LocalDate;

public class AsignacionLabor {
    private Labor labor;
    private LocalDate fechaAsignacion;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    public AsignacionLabor(Labor labor, LocalDate fechaAsignacion, LocalDate fechaInicio, LocalDate fechaFin) {
        this.labor = labor;
        this.fechaAsignacion = fechaAsignacion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public Labor getLabor() { return labor; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }

    @Override
    public String toString() {
        return labor.getNombre() + " (Inicio: " + fechaInicio + ", Fin: " + (fechaFin != null ? fechaFin : "Activa") + ")";
    }
}