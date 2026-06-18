// Profesor.java
package model;

public class Profesor extends Usuario {

    public Profesor(int id, String nombre, String apellido, String email, String contrasena) {
        super(id, nombre, apellido, email, contrasena);
    }

    @Override
    public String getRol() {
        return "PROFESOR";
    }
}