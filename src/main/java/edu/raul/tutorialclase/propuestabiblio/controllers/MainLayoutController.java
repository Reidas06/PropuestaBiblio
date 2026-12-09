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
}
