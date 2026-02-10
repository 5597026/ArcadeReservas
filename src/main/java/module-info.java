module es.carlos3.arcadereservas {
    requires javafx.controls;
    requires javafx.fxml;


    opens es.carlos3.arcadereservas to javafx.fxml;
    exports es.carlos3.arcadereservas;
}