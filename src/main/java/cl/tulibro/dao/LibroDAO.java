package cl.tulibro.dao;
import cl.tulibro.model.Libro;
import java.sql.SQLException;
import java.util.List;
public interface LibroDAO {
    List<Libro> listar() throws SQLException;
    void insertar(Libro libro) throws SQLException;
    void actualizar(Libro libro) throws SQLException;
    void eliminar(String codigo) throws SQLException;
}
