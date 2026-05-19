package com.example.demo3;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class AdminLoginController {
    @FXML
    private TextField IdTextField;

    @FXML
    private TextField PasswordTextField;

    @FXML
    private Button adminloginbutton;

    @FXML
    private Button loginBackButton;

    @FXML
    void adminloginbuttonOnAction(ActionEvent event) throws IOException{

        String id = IdTextField.getText();
        String pass = PasswordTextField.getText();
//        System.out.println(id);
//        System.out.println(pass);
        if (id.equals("123") && pass.equals("2001")) {
            //System.out.println("hello");
            HelloApplication.setRoot("ExtraBusManagement", 600, 900);

        }
    }

    @FXML
    void loginBackButtonOnAction(ActionEvent event) throws IOException {
        HelloApplication.setRoot("hello-view", 600, 900);
    }

}


