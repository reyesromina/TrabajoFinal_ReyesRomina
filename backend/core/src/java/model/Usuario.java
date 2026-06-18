
package model;

public class Usuario {
    private int id;
    private String nombre;
    private String apellido;
    private String email;
    private String contrasena;
    private Rol rol;

    public Usuario(int id, String nombre, String apellido,
                   String email, String contrasena, Rol rol) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.contrasena = contrasena;
        this.rol = rol;
    }
    //agregar metodo factory

    public boolean verificarCredenciales(String email, String contrasena) {
        return this.email.equals(email) && this.contrasena.equals(contrasena);
    }

    public void cambiarContrasena(String nueva) {
        this.contrasena = nueva;
    }

    public Rol getRol() { return rol; }
    public void setRol(Rol nuevo) { this.rol = nuevo; }   // caso 1.22
    public boolean esAdministrador() { return rol == Rol.ADMINISTRADOR; }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
}