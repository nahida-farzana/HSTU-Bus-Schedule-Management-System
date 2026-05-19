package com.example.demo3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;

import java.io.IOException;

public class HelloController {

    @FXML
    private Button Admin_button;

    @FXML
    private ImageView BusPicture;

    @FXML
    private Button Current_sc_button;

    @FXML
    private Button Fixed_Sc_button;

    @FXML
    private Text ScheduleText;

    @FXML
    void Admin_button_clicked(ActionEvent event) throws IOException {
        HelloApplication.setRoot("Admin_login", 600, 900);
    }

    @FXML
    void Current_sc_button_clicked(ActionEvent event) throws IOException {
        HelloApplication.setRoot("CurrentSchedule",600, 900);
    }

    @FXML
    void Fixed_sc_button_clicked(ActionEvent event) throws IOException {
        HelloApplication.setRoot("FixedSchedule", 660, 760);
    }

}
