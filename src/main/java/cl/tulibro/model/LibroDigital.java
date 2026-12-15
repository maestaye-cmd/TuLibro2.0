package cl.tulibro.model;
public class LibroDigital extends Libro {
    private final String formato;
    private final int tamanoMb;
    private final String licencia;
    public LibroDigital(String codigo, String titulo, String autor, int precioBase, Cliente cliente,
                        String formato, int tamanoMb, String licencia) {
        super(codigo, titulo, autor, precioBase, cliente);
        this.formato = Validar.opcion(formato, Opciones.FORMATOS, "el formato");
        this.tamanoMb = Validar.rango(tamanoMb, 1, 500, "El tamaño (MB)");
        this.licencia = Validar.opcion(licencia, Opciones.LICENCIAS, "la licencia");
    }
    public String getFormato() { return formato; }
    public int getTamanoMb() { return tamanoMb; }
    public String getLicencia() { return licencia; }
    @Override public String getTipo() { return "Digital"; }
    @Override public int calcularPrecio() { return (int) Math.round(getPrecioBase() * 1.05); }
    @Override public String obtenerDescripcion() { return formato + ", " + tamanoMb + " MB, licencia " + licencia; }
}
