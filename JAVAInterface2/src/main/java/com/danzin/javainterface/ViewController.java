package com.danzin.javainterface;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ViewController {
    //Controles visuais e os botoes e label e etc
    @FXML
    private Button btTest;

    @FXML
    public void onBtTestAction() {
        System.out.println("Click");
    }
}
