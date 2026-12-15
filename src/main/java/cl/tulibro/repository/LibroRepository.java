package cl.tulibro.repository;
import cl.tulibro.dao.*;
import cl.tulibro.model.*;
import java.sql.SQLException;
import java.util.*;
public class LibroRepository {
    private final LibroDAO libroDAO;
    private final ClienteDAO clienteDAO;
    private final List<Libro> libros = new ArrayList<>();

    public LibroRepository(LibroDAO libroDAO, ClienteDAO clienteDAO) {
        this.libroDAO = libroDAO;
        this.clienteDAO = clienteDAO;
    }
    public void recargar() throws SQLException {
        List<Libro> datos = libroDAO.listar();
        libros.clear();
        libros.addAll(datos);
    }
    public List<Libro> filtrar(String texto) {
        String t = texto == null ? "" : texto.trim().toLowerCase();
        return libros.stream().filter(l -> l.getCodigo().toLowerCase().contains(t)
                || l.getCliente().getNombre().toLowerCase().contains(t)).toList();
    }
    public String siguienteCodigo(boolean fisico) {
        String prefijo = fisico ? "LIB-FIS-" : "LIB-DIG-";
        int mayor = 0;
        for (Libro l : libros)
            if (l.getCodigo().startsWith(prefijo))
                mayor = Math.max(mayor, Integer.parseInt(l.getCodigo().substring(8)));
        return prefijo + String.format("%04d", mayor + 1);
    }
    public void registrar(Libro l) throws SQLException { libroDAO.insertar(l); recargar(); }
    public void actualizar(Libro l) throws SQLException { libroDAO.actualizar(l); recargar(); }
    public void eliminar(String codigo) throws SQLException { libroDAO.eliminar(codigo); recargar(); }
    public List<Cliente> listarClientes() throws SQLException { return clienteDAO.listar(); }
    public Cliente registrarCliente(String nombre, String email) throws SQLException {
        return clienteDAO.insertar(nombre, email);
    }
}
