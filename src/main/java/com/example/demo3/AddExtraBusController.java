package com.example.demo3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

import java.io.IOException;

public class AddExtraBusController {

    @FXML
    private TextField EnterBusButton;

    @FXML
    private TextField EnterTimeButton;

    @FXML
    private Text ErrorText;

    @FXML
    private Button SubmitButton;

    @FXML
    void SubmitButtonOnAction(ActionEvent event) throws InterruptedException, IOException {

        String busNo = EnterBusButton.getText();
        String Time = EnterTimeButton.getText();
        if((busNo.isBlank()))
        {
            ErrorText.setText("Please enter a valid Bus No");
            return;
        }
        boolean flag=false;
        for(int i=0; i<HelloApplication.schedule.HSTU.length; i++)
        {
            if(Time.equals(HelloApplication.schedule.HSTU[i].time))
            {
                flag = true;
                break;
            }
        }
        if(!flag)
        {
            ErrorText.setText("Please enter a valid time");
            return;
        }

        for(int i=0; i<HelloApplication.schedule.HSTU.length; i++)
        {
            if(Time.equals(HelloApplication.schedule.HSTU[i].time))
            {
                for(int j=0; j<5; j++)
                {
                    if(HelloApplication.schedule.HSTU[i].Allocation[j].BusNo.equals("-1"))
                    {
                        HelloApplication.schedule.HSTU[i].Allocation[j].BusNo= busNo;
                        HelloApplication.setRoot("hello-view", 600, 900);
                        return;
                    }
                }
            }
        }
    }
//    boolean isNumber(String s)
//    {
//        for(int i=0;i<s.length();i++)
//        {
////            if(i==0 && (s.charAt(i)=='D'||s.charAt(i)=='m')) return false;
//             if(s.charAt(i)<'0'||s.charAt(i)>'9')return false;
//        }
//        return true;
//    }

}
