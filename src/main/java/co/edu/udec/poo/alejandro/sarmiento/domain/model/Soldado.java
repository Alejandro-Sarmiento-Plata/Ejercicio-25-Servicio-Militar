package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class Soldado {
    private String codigoMilitar;
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private LocalDate fechaNacimiento;
    private String genero;
    private double alturaInicial;
    private double pesoInicial;
    private String direccion;
    private String telefono;
    private String email;
    private LocalDate fechaIngreso;

    private DocumentoIdentidad documento;
    private CuerpoMilitar cuerpoMilitar;
    private Rango rango;
    private UnidadMilitar unidadAsignada;
    private List<ContactoEmergencia> contactosEmergencia;
    private List<AsignacionLabor> laboresAsignadas;

    public Soldado(String codigoMilitar, String primerNombre, String segundoNombre, String primerApellido,
                   String segundoApellido, LocalDate fechaNacimiento, String genero, double alturaInicial,
                   double pesoInicial, String direccion, String telefono, String email, LocalDate fechaIngreso,
                   DocumentoIdentidad documento, CuerpoMilitar cuerpoMilitar, Rango rango) {
        this.codigoMilitar = codigoMilitar;
        this.primerNombre = primerNombre;
        this.segundoNombre = segundoNombre;
        this.primerApellido = primerApellido;
        this.segundoApellido = segundoApellido;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.alturaInicial = alturaInicial;
        this.pesoInicial = pesoInicial;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.fechaIngreso = fechaIngreso;
        this.documento = documento;
        this.cuerpoMilitar = cuerpoMilitar;
        this.rango = rango;
        this.contactosEmergencia = new ArrayList<>();
        this.laboresAsignadas = new ArrayList<>();
    }

    public int calcularEdad() {
        return Period.between(this.fechaNacimiento, LocalDate.now()).getYears();
    }

    public void agregarContactoEmergencia(ContactoEmergencia contacto) {
        this.contactosEmergencia.add(contacto);
    }

    public void agregarAsignacionLabor(AsignacionLabor asignacion) {
        this.laboresAsignadas.add(asignacion);
    }

    public String getNombreCompleto() {
        return primerNombre + " " + (segundoNombre != null ? segundoNombre + " " : "") +
                primerApellido + (segundoApellido != null ? " " + segundoApellido : "");
    }

    public String getCodigoMilitar() { return codigoMilitar; }
    public DocumentoIdentidad getDocumento() { return documento; }
    public CuerpoMilitar getCuerpoMilitar() { return cuerpoMilitar; }
    public Rango getRango() { return rango; }
    public void setRango(Rango rango) { this.rango = rango; }
    public UnidadMilitar getUnidadAsignada() { return unidadAsignada; }
    public void setUnidadAsignada(UnidadMilitar unidadAsignada) { this.unidadAsignada = unidadAsignada; }
    public List<ContactoEmergencia> getContactosEmergencia() { return contactosEmergencia; }
    public List<AsignacionLabor> getLaboresAsignadas() { return laboresAsignadas; }

    @Override
    public String toString() {
        return "Soldado [" + codigoMilitar + "] " + getNombreCompleto() +
                " | Doc: " + documento + " | Rango: " + rango.getNombre() +
                " | Cuerpo: " + cuerpoMilitar.getNombre() +
                " | Unidad: " + (unidadAsignada != null ? unidadAsignada.getNombre() : "Sin asignar");
    }
}