package co.edu.udec.poo.alejandro.sarmiento.domain.model;

public class Rango {
    private String codigo;
    private String nombre;
    private String descripcion;
    private String insignia;
    private String linea;
    private int tiempoMinimoAscensoAnios;
    private String condicionesAscenso;
    private CuerpoMilitar cuerpoMilitar;
    private Rango rangoSuperior;

    public Rango(String codigo, String nombre, String descripcion, String insignia, String linea,
                 int tiempoMinimoAscensoAnios, String condicionesAscenso, CuerpoMilitar cuerpoMilitar) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.insignia = insignia;
        this.linea = linea;
        this.tiempoMinimoAscensoAnios = tiempoMinimoAscensoAnios;
        this.condicionesAscenso = condicionesAscenso;
        this.cuerpoMilitar = cuerpoMilitar;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getLinea() { return linea; }
    public Rango getRangoSuperior() { return rangoSuperior; }
    public void setRangoSuperior(Rango rangoSuperior) { this.rangoSuperior = rangoSuperior; }

    @Override
    public String toString() {
        return "Rango [" + codigo + " - " + nombre + " (" + linea + ")]";
    }
}