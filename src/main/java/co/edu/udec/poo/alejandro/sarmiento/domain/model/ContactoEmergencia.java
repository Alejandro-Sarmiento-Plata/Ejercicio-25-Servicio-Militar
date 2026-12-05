package co.edu.udec.poo.alejandro.sarmiento.domain.model;

import java.time.LocalDate;

public class ContactoEmergencia {
    private String identificacion;
    private String nombresApellidos;
    private String genero;
    private String email;
    private String telefono;
    private LocalDate fechaNacimiento;
    private String parentesco;

    public ContactoEmergencia(String identificacion, String nombresApellidos, String genero,
                              String email, String telefono, LocalDate fechaNacimiento, String parentesco) {
        this.identificacion = identificacion;
        this.nombresApellidos = nombresApellidos;
        this.genero = genero;
        this.email = email;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
        this.parentesco = parentesco;
    }

    @Override
    public String toString() {
        return nombresApellidos + " (" + parentesco + ") - Tel: " + telefono;
    }
}