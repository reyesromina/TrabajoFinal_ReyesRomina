// Administrador.java
package model;

public class Administrador extends Usuario {

    public Administrador(int id, String nombre, String apellido, String email, String contrasena) {
        super(id, nombre, apellido, email, contrasena);   // llama al constructor del padre
    }

    @Override
    public String getRol() {
        return "ADMINISTRADOR";
    }
}