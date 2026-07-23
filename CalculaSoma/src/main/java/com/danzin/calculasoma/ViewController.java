package com.danzin.calculasoma;

import com.danzin.calculasoma.util.Alerts;
import com.danzin.calculasoma.util.Constraits;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.Locale;
import java.util.ResourceBundle;

public class ViewController implements Initializable {
    //Controles visuais e os botoes e label e etc
    @FXML
    private Button btSum;
    @FXML
    private TextField txtNumber1; //Padronizando
    @FXML
    private Label labelResult;
    @FXML
    private TextField txtNumber2;


    @FXML
    public void onBtSumAction() {
    try {
        Locale.setDefault(Locale.US);
        //conteudo das caixinhas
        double number1 = Double.parseDouble(txtNumber1.getText());
        double number2 = Double.parseDouble(txtNumber2.getText());

        double sum = number1 + number2;

        labelResult.setText("A soma e " + String.format("%.2f", sum));
    }
    catch (NumberFormatException e) { //caso digite letra no lugar de numero
        Alerts.showAlert("Error", "Parse error", e.getMessage(), Alert.AlertType.ERROR);
    }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        Constraits.setTextFieldDouble(txtNumber1); // essa funcao vai impedir que digite letras
        Constraits.setTextFieldDouble(txtNumber2); // essa funcao vai impedir que digite letras
        Constraits.setTextFieldMaxLength(txtNumber1, 12); //essa função especifica um tamanho maximo , coloco o input e o maximo de caracteres
        Constraits.setTextFieldMaxLength(txtNumber2, 12); //essa função especifica um tamanho maximo , coloco o input e o maximo de caracteres
    }
}
