package cl.tulibro.controller;
import cl.tulibro.model.*;
import cl.tulibro.repository.LibroRepository;
import java.sql.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
public class FormController {
    @FXML private TextField txtCodigo, txtTitulo, txtAutor, txtPrecio, txtNombre, txtEmail, txtPaginas, txtTamano;
    @FXML private ComboBox<String> cbTipo;
    @FXML private ComboBox<Cliente> cbCliente;
    @FXML private ComboBox<String> cbEstado;
    @FXML private ComboBox<String> cbEncuadernacion;
    @FXML private ComboBox<String> cbFormato;
    @FXML private ComboBox<String> cbLicencia;
    @FXML private Label lblError;
    private LibroRepository repo;
    private Libro original;

    @FXML private void initialize() {
        cbTipo.getItems().setAll("Físico", "Digital");
        cbEstado.getItems().setAll(Opciones.ESTADOS);
        cbEncuadernacion.getItems().setAll(Opciones.ENCUADERNACIONES);
        cbFormato.getItems().setAll(Opciones.FORMATOS);
        cbLicencia.getItems().setAll(Opciones.LICENCIAS);
        cbTipo.valueProperty().addListener((o, antes, tipo) -> cambiarTipo(tipo));
        cambiarTipo(null);
    }
    private void cambiarTipo(String tipo) {
        boolean fisico = "Físico".equals(tipo);
        boolean digital = "Digital".equals(tipo);
        txtPaginas.setDisable(!fisico);
        cbEncuadernacion.setDisable(!fisico);
        txtTamano.setDisable(!digital);
        cbFormato.setDisable(!digital);
        cbLicencia.setDisable(!digital);
        if (original == null && tipo != null) txtCodigo.setText(repo.siguienteCodigo(fisico));
    }
    public void iniciar(LibroRepository repo, Libro libro) throws SQLException {
        this.repo = repo;
        this.original = libro;
        cbCliente.getItems().setAll(repo.listarClientes());
        cbEstado.setValue(Opciones.ESTADOS[0]);
        cbEstado.setDisable(libro == null);
        if (libro == null) return;
        cbTipo.setValue(libro.getTipo());
        cbTipo.setDisable(true);
        txtCodigo.setText(libro.getCodigo());
        txtTitulo.setText(libro.getTitulo());
        txtAutor.setText(libro.getAutor());
        txtPrecio.setText(String.valueOf(libro.getPrecioBase()));
        cbEstado.setValue(libro.getEstado());
        cbCliente.getItems().stream().filter(c -> c.getId() == libro.getCliente().getId())
                .findFirst().ifPresent(cbCliente::setValue);
        if (libro instanceof LibroFisico f) {
            txtPaginas.setText(String.valueOf(f.getPaginas()));
            cbEncuadernacion.setValue(f.getEncuadernacion());
        } else if (libro instanceof LibroDigital d) {
            txtTamano.setText(String.valueOf(d.getTamanoMb()));
            cbFormato.setValue(d.getFormato());
            cbLicencia.setValue(d.getLicencia());
        }
    }
    @FXML private void guardar() {
        try {
            if (cbTipo.getValue() == null) throw new IllegalArgumentException("Seleccione el tipo");
            boolean nuevoCliente = !txtNombre.getText().isBlank() || !txtEmail.getText().isBlank();
            Cliente cliente = nuevoCliente
                    ? new Cliente(0, txtNombre.getText(), txtEmail.getText()) : cbCliente.getValue();
            Libro libro = crear(cliente); // valida todo antes de guardar
            if (nuevoCliente) {
                Cliente guardado = repo.registrarCliente(cliente.getNombre(), cliente.getEmail());
                cbCliente.getItems().add(guardado);
                cbCliente.setValue(guardado);
                txtNombre.clear();
                txtEmail.clear();
                libro.setCliente(guardado);
            }
            if (original == null) repo.registrar(libro);
            else repo.actualizar(libro);
            cerrar();
        } catch (IllegalArgumentException e) {
            lblError.setText(e.getMessage());
        } catch (SQLIntegrityConstraintViolationException e) {
            lblError.setText("Dato repetido (email o código). Elija el cliente de la lista o corrija.");
        } catch (SQLException e) {
            lblError.setText("Error de base de datos: " + e.getMessage());
        }
    }
    private Libro crear(Cliente cliente) {
        String codigo = txtCodigo.getText();
        int precio = numero(txtPrecio, "El precio base");
        Libro libro = "Físico".equals(cbTipo.getValue())
                ? new LibroFisico(codigo, txtTitulo.getText(), txtAutor.getText(), precio, cliente,
                        numero(txtPaginas, "Las páginas"), cbEncuadernacion.getValue())
                : new LibroDigital(codigo, txtTitulo.getText(), txtAutor.getText(), precio, cliente,
                        cbFormato.getValue(), numero(txtTamano, "El tamaño"), cbLicencia.getValue());
        libro.setEstado(cbEstado.getValue());
        return libro;
    }
    private int numero(TextField campo, String nombre) {
        try {
            return Integer.parseInt(campo.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nombre + ": ingrese un número entero");
        }
    }
    @FXML private void cerrar() { txtCodigo.getScene().getWindow().hide(); }
}
