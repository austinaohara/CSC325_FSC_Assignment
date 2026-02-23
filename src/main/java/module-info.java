module edu.farmingdale.fsc_gui {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.farmingdale.fsc_gui to javafx.fxml;
    exports edu.farmingdale.fsc_gui;
}