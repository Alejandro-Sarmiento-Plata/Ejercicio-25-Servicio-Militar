package co.edu.udec.poo.alejandro.sarmiento.domain.model;

public class ParticipacionEjercicio {
    private Soldado soldado;
    private double pesoPrevio;
    private int ritmoCardiacoPrevio;
    private String estadoSaludGeneral;
    private boolean aprobado;
    private double calificacion;

    public ParticipacionEjercicio(Soldado soldado, double pesoPrevio, int ritmoCardiacoPrevio,
                                  String estadoSaludGeneral, boolean aprobado, double calificacion) {
        this.soldado = soldado;
        this.pesoPrevio = pesoPrevio;
        this.ritmoCardiacoPrevio = ritmoCardiacoPrevio;
        this.estadoSaludGeneral = estadoSaludGeneral;
        this.aprobado = aprobado;
        this.calificacion = calificacion;
    }

    @Override
    public String toString() {
        return soldado.getNombreCompleto() + " | Salud: " + estadoSaludGeneral +
                " | FC: " + ritmoCardiacoPrevio + "bpm | Nota: " + calificacion + " (" + (aprobado ? "Aprobado" : "Reprobado") + ")";
    }
}