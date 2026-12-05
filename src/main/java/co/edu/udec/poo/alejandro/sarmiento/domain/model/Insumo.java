package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.time.LocalDate;

public class Insumo {
    private String codigo;
    private String nombre;
    private String marca;
    private String modelo;
    private LocalDate fechaAdquisicion;
    private String tipo;
    private int unidadesDisponibles;
    private double precio;
    private String estado;
    private boolean esDeConsumo;

    public Insumo(String codigo, String nombre, String marca, String modelo, LocalDate fechaAdquisicion,
                  String tipo, int unidadesDisponibles, double precio, String estado, boolean esDeConsumo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.modelo = modelo;
        this.fechaAdquisicion = fechaAdquisicion;
        this.tipo = tipo;
        this.unidadesDisponibles = unidadesDisponibles;
        this.precio = precio;
        this.estado = estado;
        this.esDeConsumo = esDeConsumo;
    }

    public boolean registrarSalida(int cantidad) {
        if (cantidad <= unidadesDisponibles) {
            unidadesDisponibles -= cantidad;
            return true;
        }
        return false;
    }

    public void registrarEntradaORetorno(int cantidad) {
        unidadesDisponibles += cantidad;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getUnidadesDisponibles() { return unidadesDisponibles; }
    public boolean isEsDeConsumo() { return esDeConsumo; }

    @Override
    public String toString() {
        return "Insumo [" + codigo + " - " + nombre + " (" + tipo + ")] Disponibles: " +
                unidadesDisponibles + " | Consumo: " + (esDeConsumo ? "Sí" : "No");
    }
}