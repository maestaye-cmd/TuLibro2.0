package cl.tulibro.model;
public abstract class Libro implements Vendible {
    private final String codigo;
    private String titulo;
    private String autor;
    private int precioBase;
    private String estado = Opciones.ESTADOS[0];
    private Cliente cliente;

    protected Libro(String codigo, String titulo, String autor, int precioBase, Cliente cliente) {
        if (codigo == null || !codigo.matches("LIB-(FIS|DIG)-\\d{4}"))
            throw new IllegalArgumentException("Código inválido, use LIB-FIS-0001 o LIB-DIG-0001");
        this.codigo = codigo;
        setTitulo(titulo);
        setAutor(autor);
        setPrecioBase(precioBase);
        setCliente(cliente);
    }
    public abstract String getTipo();
    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getPrecioBase() { return precioBase; }
    public String getEstado() { return estado; }
    public Cliente getCliente() { return cliente; }
    public void setTitulo(String v) { titulo = Validar.texto(v, "título", 120); }
    public void setAutor(String v) { autor = Validar.texto(v, "autor", 80); }
    public void setPrecioBase(int v) { precioBase = Validar.rango(v, 1, 1_000_000, "El precio base"); }
    public void setEstado(String v) { estado = Validar.opcion(v, Opciones.ESTADOS, "el estado"); }
    public void setCliente(Cliente v) { cliente = Validar.opcion(v, "un cliente"); }
}
