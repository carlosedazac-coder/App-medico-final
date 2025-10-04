package dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Paciente extiende Usuario
 */
public class Paciente extends Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    private int edad;
    private String tipoSangre;
    private String contactoEmergencia;
    private int inasistencias;
    private String estado; // "Activo" / "Bloqueado"
    private List<String> historial; // notas simples del médico

    public Paciente() {
        super();
        this.inasistencias = 0;
        this.estado = "Activo";
        this.historial = new ArrayList<>();
    }

    public Paciente(String id, String nombre, String telefono, String tipoSangre, String estado) {
        this();
        this.establecerId(id);
        this.establecerNombre(nombre);
        this.establecerTelefono(telefono);
        this.tipoSangre = tipoSangre;
        this.estado = estado == null ? "Activo" : estado;
    }

    // Getters / Setters
    public int obtenerEdad() { return edad; }
    public void establecerEdad(int edad) { this.edad = edad; }

    public String obtenerTipoSangre() { return tipoSangre; }
    public void establecerTipoSangre(String tipoSangre) { this.tipoSangre = tipoSangre; }

    public String obtenerContactoEmergencia() { return contactoEmergencia; }
    public void establecerContactoEmergencia(String contactoEmergencia) {
        this.contactoEmergencia = contactoEmergencia;
    }

    public int obtenerInasistencias() { return inasistencias; }
    public void establecerInasistencias(int inasistencias) { this.inasistencias = inasistencias; }

    public String obtenerEstado() { return estado; }
    public void establecerEstado(String estado) { this.estado = estado; }

    public List<String> obtenerHistorial() { return historial; }
    public void establecerHistorial(List<String> historial) { this.historial = historial; }

    // Método para registrar inasistencia
    public void registrarInasistencia() {
        this.inasistencias++;
        if (this.inasistencias >= 3) {
            this.estado = "Bloqueado";
        }
    }

    @Override
    public String obtenerNombreCompleto() {
        return super.obtenerNombreCompleto();
    }
}