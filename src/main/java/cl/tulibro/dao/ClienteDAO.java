package cl.tulibro.dao;
import cl.tulibro.model.Cliente;
import java.sql.SQLException;
import java.util.List;
public interface ClienteDAO {
    List<Cliente> listar() throws SQLException;
    Cliente insertar(String nombre, String email) throws SQLException;
}
