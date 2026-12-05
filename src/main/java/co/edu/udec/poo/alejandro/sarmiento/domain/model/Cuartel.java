package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Cuartel {
    private String codigo;
    private String nombre;
    private String direccion;
    private List<UnidadMilitar> unidadesAlojadas;

    public Cuartel(String codigo, String nombre, String direccion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.unidadesAlojadas = new ArrayList<>();
    }

    public void alojarUnidad(UnidadMilitar unidad) {
        this.unidadesAlojadas.add(unidad);
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public List<UnidadMilitar> getUnidadesAlojadas() { return unidadesAlojadas; }

    @Override
    public String toString() {
        return "Cuartel [" + codigo + " - " + nombre + ", Dir: " + direccion + "]";
    }
}