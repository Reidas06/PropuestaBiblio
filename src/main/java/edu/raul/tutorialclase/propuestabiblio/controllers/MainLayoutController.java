package edu.raul.tutorialclase.propuestabiblio.controllers;

import edu.raul.tutorialclase.propuestabiblio.navigation.NavigationManager;
import edu.raul.tutorialclase.propuestabiblio.navigation.ViewType;
import javafx.fxml.FXML;

import java.util.Objects;

public class MainLayoutController {
    private NavigationManager navigationManager;

    public void setNavigationManager(NavigationManager manager){
        this.navigationManager = Objects.requireNonNull(manager);
    }

    @FXML
    private void abrirBiblio(){navigationManager.navegarA(ViewType.VISTA_BIBLIO);}
    @FXML
    private void abrirCatalogo(){navigationManager.navegarA(ViewType.VISTA_CATALOGO);}
    @FXML
    private void abrirAyuda(){navigationManager.navegarA(ViewType.VISTA_AYUDA);}
}
