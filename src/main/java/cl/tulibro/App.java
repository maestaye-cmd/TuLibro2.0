package cl.tulibro;
import cl.tulibro.controller.MainController;
import cl.tulibro.dao.*;
import cl.tulibro.repository.LibroRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class App extends Application {
    @Override public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("main.fxml"));
        Scene scene = new Scene(loader.load(), 1100, 500);
        scene.getStylesheets().add(App.class.getResource("estilos.css").toExternalForm());
        MainController controller = loader.getController();
        controller.iniciar(new LibroRepository(new LibroDAOImpl(), new ClienteDAOImpl()));
        stage.setTitle("TuLibro");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
