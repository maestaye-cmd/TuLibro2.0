package cl.tulibro.dao;
import cl.tulibro.db.ConexionBD;
import cl.tulibro.model.*;
import java.sql.*;
import java.util.*;
public class LibroDAOImpl implements LibroDAO {
    @Override public List<Libro> listar() throws SQLException {
        String sql = """
            SELECT l.*, c.nombre, c.email, f.paginas, f.encuadernacion, d.formato, d.tamano_mb, d.licencia
            FROM libro l JOIN cliente c ON c.id = l.cliente_id
            LEFT JOIN libro_fisico f ON f.codigo = l.codigo
            LEFT JOIN libro_digital d ON d.codigo = l.codigo
            ORDER BY l.codigo""";
        List<Libro> lista = new ArrayList<>();
        try (Connection c = ConexionBD.obtener();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }
    private Libro mapear(ResultSet rs) throws SQLException {
        Cliente cli = new Cliente(rs.getInt("cliente_id"), rs.getString("nombre"), rs.getString("email"));
        String codigo = rs.getString("codigo"), titulo = rs.getString("titulo"), autor = rs.getString("autor");
        int precio = rs.getInt("precio_base");
        Libro libro = rs.getString("encuadernacion") != null
            ? new LibroFisico(codigo, titulo, autor, precio, cli, rs.getInt("paginas"),
                    rs.getString("encuadernacion"))
            : new LibroDigital(codigo, titulo, autor, precio, cli, rs.getString("formato"),
                    rs.getInt("tamano_mb"), rs.getString("licencia"));
        libro.setEstado(rs.getString("estado"));
        return libro;
    }
    @Override public void insertar(Libro l) throws SQLException {
        String detalle = l instanceof LibroFisico
            ? "INSERT INTO libro_fisico (paginas, encuadernacion, codigo) VALUES (?, ?, ?)"
            : "INSERT INTO libro_digital (formato, tamano_mb, licencia, codigo) VALUES (?, ?, ?, ?)";
        guardar("INSERT INTO libro (titulo, autor, precio_base, estado, cliente_id, codigo) VALUES (?,?,?,?,?,?)", detalle, l);
    }
    @Override public void actualizar(Libro l) throws SQLException {
        String detalle = l instanceof LibroFisico
            ? "UPDATE libro_fisico SET paginas=?, encuadernacion=? WHERE codigo=?"
            : "UPDATE libro_digital SET formato=?, tamano_mb=?, licencia=? WHERE codigo=?";
        guardar("UPDATE libro SET titulo=?, autor=?, precio_base=?, estado=?, cliente_id=? WHERE codigo=?", detalle, l);
    }
    private void guardar(String sqlLibro, String sqlDetalle, Libro l) throws SQLException {
        try (Connection c = ConexionBD.obtener()) {
            c.setAutoCommit(false); // las dos tablas se guardan juntas o ninguna
            try (PreparedStatement a = c.prepareStatement(sqlLibro);
                 PreparedStatement b = c.prepareStatement(sqlDetalle)) {
                a.setString(1, l.getTitulo());
                a.setString(2, l.getAutor());
                a.setInt(3, l.getPrecioBase());
                a.setString(4, l.getEstado());
                a.setInt(5, l.getCliente().getId());
                a.setString(6, l.getCodigo());
                if (l instanceof LibroFisico f) {
                    b.setInt(1, f.getPaginas());
                    b.setString(2, f.getEncuadernacion());
                    b.setString(3, f.getCodigo());
                } else if (l instanceof LibroDigital d) {
                    b.setString(1, d.getFormato());
                    b.setInt(2, d.getTamanoMb());
                    b.setString(3, d.getLicencia());
                    b.setString(4, d.getCodigo());
                }
                if (a.executeUpdate() != 1 || b.executeUpdate() != 1) throw new SQLException("No se guardó el libro");
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }
    @Override public void eliminar(String codigo) throws SQLException {
        try (Connection c = ConexionBD.obtener();
             PreparedStatement ps = c.prepareStatement("DELETE FROM libro WHERE codigo = ?")) {
            ps.setString(1, codigo);
            if (ps.executeUpdate() != 1) throw new SQLException("El libro ya no existe");
        }
    }
}
