package edu.raul.tutorialclase.propuestabiblio;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        URL ubicacion = App.class.getResource("/edu/raul/tutorialclase/propuestabiblio/views/");
    }
        public static void main(String[] args) {
            Application.launch(App.class, args);
        }
}
