package edu.raul.tutorialclase.propuestabiblio.navigation;

public enum ViewType {
    VISTA_BIBLIO("inicio-view.fxml", "Inicio"),
    VISTA_CATALOGO("catalogo-view.fxml", "Catalogo"),
    VISTA_AYUDA("ayuda-view.fxml", "Ayuda");

    private static final String CARPETA_VISTAS = "/edu/raul/tutorialclase/propuestabiblio/views/";

    private final String archivoFXML;
    private final String titulo;

    ViewType(String archivoFXML, String titulo){
        this.archivoFXML = archivoFXML;
        this.titulo = titulo;
    }

    public String getRutaFXML(){
        return CARPETA_VISTAS + archivoFXML;
    }

    public String getTitulo() {
        return titulo;
    }
}
