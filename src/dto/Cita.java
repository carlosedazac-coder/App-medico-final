package dto;

import java.io.Serializable;

/**
 * Representa una cita médica (SIMPLIFICADA)
 */
public class Cita implements Serializable, Comparable<Cita> {
    private static final long serialVersionUID = 1L;

    private String idCita;
    private String fechaCita;
    private String horaCita;
    private String idPaciente;
    private String idMedico;
    private String especialidad;
    private String estado; // "Programada" / "Atendida" / "Inasistencia"

    public Cita() {
        this.estado = "Programada";
    }

    // Getters / Setters
    public String obtenerIdCita() { return idCita; }
    public void establecerIdCita(String idCita) { this.idCita = idCita; }

    public String obtenerFechaCita() { return fechaCita; }
    public void establecerFechaCita(String fechaCita) { this.fechaCita = fechaCita; }

    public String obtenerHoraCita() { return horaCita; }
    public void establecerHoraCita(String horaCita) { this.horaCita = horaCita; }

    public String obtenerIdPaciente() { return idPaciente; }
    public void establecerIdPaciente(String idPaciente) { this.idPaciente = idPaciente; }

    public String obtenerIdMedico() { return idMedico; }
    public void establecerIdMedico(String idMedico) { this.idMedico = idMedico; }

    public String obtenerEspecialidad() { return especialidad; }
    public void establecerEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String obtenerEstado() { return estado; }
    public void establecerEstado(String estado) { this.estado = estado; }

    // Utilidades
    public boolean estaProgramada() {
        return "Programada".equals(this.estado);
    }

    public String obtenerInformacionCompleta() {
        return "Cita " + idCita + " - " + fechaCita + " " + horaCita +
                " | Paciente: " + idPaciente + " | Médico: " + idMedico +
                " | Especialidad: " + especialidad + " | Estado: " + estado;
    }

    // Ordenar por hora
    @Override
    public int compareTo(Cita otra) {
        if (this.horaCita == null || otra.horaCita == null) return 0;
        return this.horaCita.compareTo(otra.horaCita);
    }
}