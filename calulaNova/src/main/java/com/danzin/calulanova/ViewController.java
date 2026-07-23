package com.danzin.calulanova;

import com.danzin.calulanova.model.entities.Person;
import com.danzin.calulanova.util.Alerts;
import com.danzin.calulanova.util.Constraits;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.util.Callback;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class ViewController implements Initializable {
    //Controles visuais e os botoes e label e etc
    @FXML
    private ComboBox<Person> comboBoxPerson; // Caixinha para selecionar o combobox

    @FXML
    private Button btnAll;

    private ObservableList<Person> observableList ;

    @FXML
    public void onBtAllAction() {
        for (Person person : comboBoxPerson.getItems()) { //para cada elemento vai mostrar na tela essa pessoa
            System.out.println(person);
        }
    }

    @FXML
    public void onComboBoxPersonAction() { //quando selecionar o item vai imprimir no console
        Person person = comboBoxPerson.getSelectionModel().getSelectedItem(); //Pega o item selecionado
        System.out.println(person);
        System.out.println(person.getName());
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        List<Person> list = new ArrayList<>();
        list.add(new Person(1 , "Danzin", "danzin@gmail.com"));
        list.add(new Person(2 , "Maria", "maria@gmail.com"));
        list.add(new Person(3 , "Mauro", "mauro@gmail.com"));

        observableList = FXCollections.observableArrayList(list);
        comboBoxPerson.setItems(observableList); //carrega os elementps no combobox, vai usar o toString da model Person


        Callback<ListView<Person>, ListCell<Person>> factory = lv -> new ListCell<Person>() { // esse metodo faz trazer no combobox apenas o name
            @Override
            protected void updateItem(Person item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? "" : item.getName());
            }
        };
        comboBoxPerson.setCellFactory(factory);
        comboBoxPerson.setButtonCell(factory.call(null));
    }
}
