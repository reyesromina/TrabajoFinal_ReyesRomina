// Usuario.java
package model;

public abstract class Usuario {
    protected int id;
    protected String nombre;
    protected String apellido;
    protected String email;
    protected String contrasena;

    public Usuario(int id, String nombre, String apellido, String email, String contrasena) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.contrasena = contrasena;
    }

    // comportamiento que TODOS los usuarios comparten
    public boolean verificarCredenciales(String email, String contrasena) {
        return this.email.equals(email) && this.contrasena.equals(contrasena);
    }

    public void cambiarContrasena(String nueva) {
        this.contrasena = nueva;
    }

    // cada subclase está obligada a decir cuál es su rol
    public abstract String getRol();

    public String getNombre() { return nombre; }
    public int getId() { return id; }
}