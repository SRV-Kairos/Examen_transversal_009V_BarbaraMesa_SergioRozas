package cl.duoc.registro;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {


        FXMLLoader loader = new FXMLLoader(App.class.getResource(
                "view/main-view.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Sistema de Registro de Transporte Escolar.");
        stage.setScene(scene);
        stage.show();
    }


}
