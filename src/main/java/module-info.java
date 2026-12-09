module edu.raul.tutorialclase.propuestabiblio {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.raul.tutorialclase.propuestabiblio to javafx.fxml;
    exports edu.raul.tutorialclase.propuestabiblio;
}