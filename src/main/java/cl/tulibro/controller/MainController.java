package cl.tulibro.controller;
import cl.tulibro.model.*;
import cl.tulibro.repository.LibroRepository;
import java.io.IOException;
import java.sql.SQLException;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.*;
import javafx.fxml.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.*;
public class MainController {
    @FXML private TextField txtBuscar;
    @FXML private TableView<Libro> tabla;
    @FXML private TableColumn<Libro, String> colCodigo, colTitulo, colTipo, colEncuadernacion, colFormato, colCliente, colEstado, colPrecio;
    @FXML private Button btnEditar, btnEliminar;
    private final ObservableList<Libro> datos = FXCollections.observableArrayList();
    private LibroRepository repo;

    @FXML private void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTitulo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colEncuadernacion.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue() instanceof LibroFisico f ? f.getEncuadernacion() : "-"));
        colFormato.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue() instanceof LibroDigital d ? d.getFormato() : "-"));
        colCliente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().getNombre()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colPrecio.setCellValueFactory(c -> new SimpleStringProperty("$" + c.getValue().calcularPrecio()));
        tabla.setItems(datos);
        btnEditar.disableProperty().bind(tabla.getSelectionModel().selectedItemProperty().isNull());
        btnEliminar.disableProperty().bind(tabla.getSelectionModel().selectedItemProperty().isNull());
        txtBuscar.textProperty().addListener((o, antes, ahora) -> refrescar());
    }
    public void iniciar(LibroRepository repo) {
        this.repo = repo;
        try {
            repo.recargar();
            refrescar();
        } catch (SQLException e) {
            error("No se pudo conectar. Revise que MySQL esté iniciado.\n" + e.getMessage());
        }
    }
    private void refrescar() {
        if (repo != null) datos.setAll(repo.filtrar(txtBuscar.getText()));
    }
    @FXML private void nuevo() { abrirFormulario(null); }
    @FXML private void editar() { abrirFormulario(tabla.getSelectionModel().getSelectedItem()); }
    @FXML private void eliminar() {
        Libro libro = tabla.getSelectionModel().getSelectedItem();
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, "¿Eliminar " + libro.getCodigo() + "?");
        a.getDialogPane().getStylesheets().addAll(tabla.getScene().getStylesheets());
        if (a.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) return;
        try {
            repo.eliminar(libro.getCodigo());
            refrescar();
        } catch (SQLException e) {
            error("No se pudo eliminar: " + e.getMessage());
        }
    }
    private void abrirFormulario(Libro libro) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/tulibro/form.fxml"));
            Scene scene = new Scene(loader.load());
            scene.getStylesheets().addAll(tabla.getScene().getStylesheets());
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(libro == null ? "Nuevo libro" : "Editar libro");
            stage.setScene(scene);
            FormController form = loader.getController();
            form.iniciar(repo, libro);
            stage.showAndWait();
            refrescar();
        } catch (IOException | SQLException e) {
            error("No se pudo abrir el formulario: " + e.getMessage());
        }
    }
    private void error(String mensaje) {
        Alert a = new Alert(Alert.AlertType.ERROR, mensaje);
        if (tabla.getScene() != null) a.getDialogPane().getStylesheets().addAll(tabla.getScene().getStylesheets());
        a.showAndWait();
    }
}
