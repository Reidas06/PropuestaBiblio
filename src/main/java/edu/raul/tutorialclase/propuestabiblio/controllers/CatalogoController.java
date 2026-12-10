package edu.raul.tutorialclase.propuestabiblio.controllers;

import edu.raul.tutorialclase.propuestabiblio.navigation.NavigationAware;
import edu.raul.tutorialclase.propuestabiblio.navigation.NavigationManager;
import edu.raul.tutorialclase.propuestabiblio.navigation.ViewType;
import javafx.fxml.FXML;

import java.util.Objects;

public class CatalogoController implements NavigationAware {
    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager manager) {
        this.navigationManager = Objects.requireNonNull(manager);
    }

    @FXML
    private void abrirAyuda(){
        navigationManager.navegarA(ViewType.VISTA_AYUDA);
    }
}
