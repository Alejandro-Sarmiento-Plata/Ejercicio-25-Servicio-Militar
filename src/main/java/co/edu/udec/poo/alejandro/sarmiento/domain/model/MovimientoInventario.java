package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.time.LocalDate;

public class MovimientoInventario {
    private String id;
    private Insumo insumo;
    private Soldado soldado;
    private Actividad actividad;
    private String tipoMovimiento;
    private int cantidad;
    private LocalDate fecha;

    public MovimientoInventario(String id, Insumo insumo, Soldado soldado, Actividad actividad,
                                String tipoMovimiento, int cantidad, LocalDate fecha) {
        this.id = id;
        this.insumo = insumo;
        this.soldado = soldado;
        this.actividad = actividad;
        this.tipoMovimiento = tipoMovimiento;
        this.cantidad = cantidad;
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Mov [" + id + "] " + tipoMovimiento + " x" + cantidad + " de " + insumo.getNombre() +
                " | Soldado: " + (soldado != null ? soldado.getNombreCompleto() : "Almacén") +
                " | Fecha: " + fecha;
    }
}