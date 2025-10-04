package dto;

import java.io.Serializable;

/**
 * Representa una especialidad médica
 */
public class Especialidad implements Serializable {
    private static final long serialVersionUID = 1L;

    private String idEspecialidad;
    private String nombre;
    private String descripcion;

    public Especialidad() { }

    public Especialidad(String idEspecialidad, String nombre, String descripcion) {
        this.idEspecialidad = idEspecialidad;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String obtenerIdEspecialidad() { return idEspecialidad; }
    public void establecerIdEspecialidad(String idEspecialidad) {
        this.idEspecialidad = idEspecialidad;
    }

    public String obtenerNombre() { return nombre; }
    public void establecerNombre(String nombre) { this.nombre = nombre; }

    public String obtenerDescripcion() { return descripcion; }
    public void establecerDescripcion(String descripcion) { this.descripcion = descripcion; }

    @Override
    public String toString() {
        return nombre + " (" + idEspecialidad + ")";
    }

    // Especialidades predeterminadas
    public static Especialidad[] crearEspecialidadesPredeterminadas() {
        Especialidad[] esp = new Especialidad[5];
        esp[0] = new Especialidad("CARD", "Cardiología", "Enfermedades del corazón");
        esp[1] = new Especialidad("PEDI", "Pediatría", "Niños y adolescentes");
        esp[2] = new Especialidad("NEUR", "Neurología", "Sistema nervioso");
        esp[3] = new Especialidad("DERM", "Dermatología", "Piel");
        esp[4] = new Especialidad("MEDG", "Medicina General", "Atención general");
        return esp;
    }
}