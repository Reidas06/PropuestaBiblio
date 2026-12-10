package edu.raul.tutorialclase.propuestabiblio.controllers;

import edu.raul.tutorialclase.propuestabiblio.navigation.NavigationAware;
import edu.raul.tutorialclase.propuestabiblio.navigation.NavigationManager;
import edu.raul.tutorialclase.propuestabiblio.navigation.ViewType;
import javafx.fxml.FXML;

public class AyudaController implements NavigationAware {

    @FXML
    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager navigationManager) {
        this.navigationManager = navigationManager;
    }

    @FXML
    private void VolverInicio(){
        navigationManager.navegarA(ViewType.VISTA_BIBLIO);
    }

}
