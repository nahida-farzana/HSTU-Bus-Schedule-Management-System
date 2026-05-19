package com.example.demo3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.io.IOException;

public class ExtraBusManagementController {

    @FXML
    private Button ExtraBusButton;

    @FXML
    void ExtraBusButtonOnAction(ActionEvent event) throws IOException {
        HelloApplication.setRoot("AddExtraBus", 600, 900);

    }
}
