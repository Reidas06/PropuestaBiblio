package edu.raul.tutorialclase.propuestabiblio.controllers;

import edu.raul.tutorialclase.propuestabiblio.navigation.NavigationAware;
import edu.raul.tutorialclase.propuestabiblio.navigation.NavigationManager;
import edu.raul.tutorialclase.propuestabiblio.navigation.ViewType;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.util.Objects;

public class InicioController implements NavigationAware {

    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    @FXML
    private void abrirCatalogo(){
        navigationManager.navegarA(ViewType.VISTA_CATALOGO);
    }

}
