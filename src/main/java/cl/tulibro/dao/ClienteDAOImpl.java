package cl.tulibro.dao;
import cl.tulibro.db.ConexionBD;
import cl.tulibro.model.Cliente;
import java.sql.*;
import java.util.*;
public class ClienteDAOImpl implements ClienteDAO {
    @Override public List<Cliente> listar() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        try (Connection c = ConexionBD.obtener();
             PreparedStatement ps = c.prepareStatement("SELECT id, nombre, email FROM cliente ORDER BY nombre");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(new Cliente(rs.getInt(1), rs.getString(2), rs.getString(3)));
        }
        return lista;
    }
    @Override public Cliente insertar(String nombre, String email) throws SQLException {
        Cliente valido = new Cliente(0, nombre, email);
        try (Connection c = ConexionBD.obtener();
             PreparedStatement ps = c.prepareStatement("INSERT INTO cliente (nombre, email) VALUES (?, ?)",
                     Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, valido.getNombre());
            ps.setString(2, valido.getEmail());
            if (ps.executeUpdate() != 1) throw new SQLException("No se registró el cliente");
            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return new Cliente(rs.getInt(1), valido.getNombre(), valido.getEmail());
            }
        }
    }
}
