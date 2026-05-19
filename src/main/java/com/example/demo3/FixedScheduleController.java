package com.example.demo3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

import java.io.IOException;

public class FixedScheduleController {

    @FXML
    private ImageView schedulePic;

    @FXML
    private Button fixedBackButton;

    @FXML
    void fixedBackButtonOnAction(ActionEvent event) throws IOException {
        HelloApplication.setRoot("hello-view", 600, 900);
    }

}
