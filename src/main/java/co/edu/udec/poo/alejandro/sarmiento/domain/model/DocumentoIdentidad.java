package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.time.LocalDate;

public class DocumentoIdentidad {
    private String numero;
    private String tipo;
    private LocalDate fechaExpedicion;
    private String lugarExpedicion;
    private String tipoSangre;

    public DocumentoIdentidad(String numero, String tipo, LocalDate fechaExpedicion, String lugarExpedicion, String tipoSangre) {
        this.numero = numero;
        this.tipo = tipo;
        this.fechaExpedicion = fechaExpedicion;
        this.lugarExpedicion = lugarExpedicion;
        this.tipoSangre = tipoSangre;
    }

    public String getNumero() { return numero; }
    public String getTipo() { return tipo; }
    public String getTipoSangre() { return tipoSangre; }

    @Override
    public String toString() {
        return tipo + " " + numero + " (RH: " + tipoSangre + ")";
    }
}