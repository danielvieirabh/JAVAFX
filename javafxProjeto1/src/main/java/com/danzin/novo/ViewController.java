package com.danzin.novo;

import com.danzin.novo.util.Alerts;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

public class ViewController {
    //Controles visuais e os botoes e label e etc
    @FXML
    private Button btTest;

    //QUnado clicar no botao , ele imprime no console
    @FXML
    public void onBtTestAction() {
        Alerts.showAlert("Alerta Danzin te comeu", "Alert Header", "Conteudo Hello World!", Alert.AlertType.ERROR);
        System.out.println("Click");
    }

}
