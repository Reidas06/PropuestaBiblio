package edu.raul.tutorialclase.propuestabiblio.controllers;

import edu.raul.tutorialclase.propuestabiblio.navigation.NavigationAware;
import edu.raul.tutorialclase.propuestabiblio.navigation.NavigationManager;
import edu.raul.tutorialclase.propuestabiblio.navigation.ViewType;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Objects;

public class CatalogoController implements NavigationAware {
    @FXML
    private TextField txtBusqueda;

    @FXML
    private Label lblTexto;

    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    @FXML
    private void initialize(){
        txtBusqueda.textProperty().addListener(
                (observable, oldv, newv) -> {
                    lblTexto.setText("Texto escrito: " + newv);
        });
    }

    @FXML
    private void abrirAyuda(){
        navigationManager.navegarA(ViewType.VISTA_AYUDA);
    }
}
