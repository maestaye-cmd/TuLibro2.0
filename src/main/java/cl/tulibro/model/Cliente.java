package cl.tulibro.model;
public class Cliente {
    private final int id;
    private final String nombre;
    private final String email;
    public Cliente(int id, String nombre, String email) {
        this.id = id;
        this.nombre = Validar.texto(nombre, "nombre", 80);
        this.email = Validar.texto(email, "email", 100);
        if (!this.email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+"))
            throw new IllegalArgumentException("Email inválido, use el formato nombre@dominio.cl");
    }
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    @Override public String toString() { return nombre + " (" + email + ")"; }
}
