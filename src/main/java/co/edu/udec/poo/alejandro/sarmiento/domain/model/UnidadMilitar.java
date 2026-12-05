package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class UnidadMilitar {
    private String codigo;
    private String nombre;
    private String tipoUnidad;
    private LocalDate fechaCreacion;
    private String direccion;
    private String objetivo;
    private String mision;
    private CuerpoMilitar cuerpoMilitar;
    private Soldado comandante;
    private UnidadMilitar unidadSuperior;
    private List<UnidadMilitar> subUnidades;

    public UnidadMilitar(String codigo, String nombre, String tipoUnidad, LocalDate fechaCreacion,
                         String direccion, String objetivo, String mision, CuerpoMilitar cuerpoMilitar) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipoUnidad = tipoUnidad;
        this.fechaCreacion = fechaCreacion;
        this.direccion = direccion;
        this.objetivo = objetivo;
        this.mision = mision;
        this.cuerpoMilitar = cuerpoMilitar;
        this.subUnidades = new ArrayList<>();
    }

    public void agregarSubUnidad(UnidadMilitar subUnidad) {
        subUnidad.setUnidadSuperior(this);
        this.subUnidades.add(subUnidad);
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getTipoUnidad() { return tipoUnidad; }
    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public String getDireccion() { return direccion; }
    public String getObjetivo() { return objetivo; }
    public String getMision() { return mision; }
    public CuerpoMilitar getCuerpoMilitar() { return cuerpoMilitar; }
    public Soldado getComandante() { return comandante; }
    public void setComandante(Soldado comandante) { this.comandante = comandante; }
    public UnidadMilitar getUnidadSuperior() { return unidadSuperior; }
    public void setUnidadSuperior(UnidadMilitar unidadSuperior) { this.unidadSuperior = unidadSuperior; }
    public List<UnidadMilitar> getSubUnidades() { return subUnidades; }

    @Override
    public String toString() {
        return tipoUnidad + " [" + codigo + " - " + nombre + " | Cuerpo: " + cuerpoMilitar.getNombre() + "]";
    }
}