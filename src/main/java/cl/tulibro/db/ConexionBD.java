package cl.tulibro.db;
import java.sql.*;
public final class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/tulibro";
    private static final String USUARIO = "root";
    private static final String CLAVE = ""; // valor por defecto de XAMPP
    private ConexionBD() {}
    public static Connection obtener() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
    public static void cerrar(Connection c) throws SQLException {
        if (c != null) c.close();
    }
}
