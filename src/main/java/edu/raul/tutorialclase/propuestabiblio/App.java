package edu.raul.tutorialclase.propuestabiblio;

import edu.raul.tutorialclase.propuestabiblio.controllers.MainLayoutController;
import edu.raul.tutorialclase.propuestabiblio.navigation.NavigationManager;
import edu.raul.tutorialclase.propuestabiblio.navigation.ViewType;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        URL ubicacion = App.class.getResource("/edu/raul/tutorialclase/propuestabiblio/views/main-layout.fxml");

        if (ubicacion == null) {
            throw new IOException("No se encontró el main-layout.fxml");
        }

        FXMLLoader loader = new FXMLLoader(ubicacion);
        BorderPane layoutPrincipal = loader.load();

        NavigationManager navigationManager = new NavigationManager(layoutPrincipal);

        MainLayoutController controladorMenu = loader.getController();
        controladorMenu.setNavigationManager(navigationManager);

        navigationManager.navegarA(ViewType.VISTA_BIBLIO);

        Scene escena = new Scene(layoutPrincipal, 760, 460);
        stage.setTitle("Biblioteca");
        stage.setScene(escena);
        stage.show();
    }

    public static void main(String[] args) {Application.launch(App.class, args);}
}
