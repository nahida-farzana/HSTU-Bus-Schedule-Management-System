package com.example.demo3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class CurrentScheduleController implements Initializable {
    String currentTime;

    @FXML
    private VBox currentBus;

    @FXML
    private VBox CurrentBusCity;


    @FXML
    private Button currentBackButton;



    String nextBusTime;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        currentTime=java.time.LocalTime.now().toString();
        double hour=Double.parseDouble(currentTime.substring(0,2));
        double minute=Double.parseDouble(currentTime.substring(3,5));
        for(int i=0;i<HelloApplication.schedule.HSTU.length;i++)
        {
            int  scheduleHour=(int)Double.parseDouble(HelloApplication.schedule.HSTU[i].time.substring(0,2));
            int scheduleMin=(int)Double.parseDouble(HelloApplication.schedule.HSTU[i].time.substring(3,5));
            int x=scheduleHour*60+scheduleMin;
            int y=(int)(hour*60+minute);
            if(y<=x)
            {
                Text text=new Text();
                text.setText(HelloApplication.schedule.HSTU[i].toString());
                currentBus.getChildren().add(text);
            }

        }


        for(int i=0;i<HelloApplication.schedule.City.length;i++)
        {
            //System.out.println(HelloApplication.schedule.City[i].time);
            int  scheduleHour=(int)Double.parseDouble(HelloApplication.schedule.City[i].time.substring(0,2));
            int scheduleMin=(int)Double.parseDouble(HelloApplication.schedule.City[i].time.substring(3,5));
            int x=scheduleHour*60+scheduleMin;
            int y=(int)(hour*60+minute);
            if(y<=x)
            {
                Text text1=new Text();
                text1.setText(HelloApplication.schedule.City[i].toString());
                CurrentBusCity.getChildren().add(text1);
            }

        }

    }

    @FXML
    void currentBackButtonOnAction(ActionEvent event) throws IOException {
        HelloApplication.setRoot("hello-view", 600, 900);
    }
}
