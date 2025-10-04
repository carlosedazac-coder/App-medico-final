package dto;

import java.io.Serializable;

/**
 * Clase base Usuario con getters y setters en español
 */
public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String nombre;
    private String apellido;
    private String fechaNacimiento;
    private String barrio;
    private String telefono;
    private String email;
    private String clave;

    public Usuario() { }

    // Getters y Setters
    public String obtenerId() { return id; }
    public void establecerId(String id) { this.id = id; }

    public String obtenerNombre() { return nombre; }
    public void establecerNombre(String nombre) { this.nombre = nombre; }

    public String obtenerApellido() { return apellido; }
    public void establecerApellido(String apellido) { this.apellido = apellido; }

    public String obtenerFechaNacimiento() { return fechaNacimiento; }
    public void establecerFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String obtenerBarrio() { return barrio; }
    public void establecerBarrio(String barrio) { this.barrio = barrio; }

    public String obtenerTelefono() { return telefono; }
    public void establecerTelefono(String telefono) { this.telefono = telefono; }

    public String obtenerEmail() { return email; }
    public void establecerEmail(String email) { this.email = email; }

    public String obtenerClave() { return clave; }
    public void establecerClave(String clave) { this.clave = clave; }

    // Utilidades
    public String obtenerNombreCompleto() {
        String n = nombre == null ? "" : nombre;
        String a = apellido == null ? "" : apellido;
        return (n + " " + a).trim();
    }

    public boolean autenticar(String claveIntentada) {
        if (this.clave == null || claveIntentada == null) return false;
        return this.clave.equals(claveIntentada);
    }
}