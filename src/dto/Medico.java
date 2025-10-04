package dto;

import java.io.Serializable;

/**
 * Medico extiende Usuario
 */
public class Medico extends Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    private String especialidad;
    private String numeroRegistroMedico;
    private String estado; // "Activo" / "Inactivo"

    public Medico() {
        super();
        this.estado = "Activo";
    }

    public Medico(String id, String nombre, String especialidad) {
        super();
        this.establecerId(id);
        this.establecerNombre(nombre);
        this.especialidad = especialidad;
        this.estado = "Activo";
    }

    // Getters / Setters
    public String obtenerEspecialidad() { return especialidad; }
    public void establecerEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String obtenerNumeroRegistroMedico() { return numeroRegistroMedico; }
    public void establecerNumeroRegistroMedico(String numeroRegistroMedico) {
        this.numeroRegistroMedico = numeroRegistroMedico;
    }

    public String obtenerEstado() { return estado; }
    public void establecerEstado(String estado) { this.estado = estado; }

    @Override
    public String obtenerNombreCompleto() {
        String base = super.obtenerNombreCompleto();
        return base + (especialidad != null ? " (" + especialidad + ")" : "");
    }
}