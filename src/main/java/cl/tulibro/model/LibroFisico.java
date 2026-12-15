package cl.tulibro.model;
public class LibroFisico extends Libro {
    private final int paginas;
    private final String encuadernacion;
    public LibroFisico(String codigo, String titulo, String autor, int precioBase, Cliente cliente,
                       int paginas, String encuadernacion) {
        super(codigo, titulo, autor, precioBase, cliente);
        this.paginas = Validar.rango(paginas, 1, 3000, "Las páginas");
        this.encuadernacion = Validar.opcion(encuadernacion, Opciones.ENCUADERNACIONES, "la encuadernación");
    }
    public int getPaginas() { return paginas; }
    public String getEncuadernacion() { return encuadernacion; }
    @Override public String getTipo() { return "Físico"; }
    @Override public int calcularPrecio() { return (int) Math.round(getPrecioBase() * 1.19); }
    @Override public String obtenerDescripcion() { return paginas + " páginas, " + encuadernacion; }
}
