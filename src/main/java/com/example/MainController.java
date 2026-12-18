package com.example;

import java.util.HashSet;
import java.util.Set;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class MainController {

    @FXML
    private TextField countField;

    @FXML
    private GridPane gridLottery;

    Set<Integer> numberSet = new HashSet<>(); 

    @FXML
    void onClickAboutButton(ActionEvent event) {
        
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("Otoslotto");
        alert.setContentText("Otoslotto\nVerzió: 1.0\nSzerző: Magyar Márk");
        alert.initOwner(App.currentStage);
        alert.show();

    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();

    }

    @FXML
    void onClickSaveButton(ActionEvent event) {
        StringBuffer sb = new StringBuffer();
        int count = 0;
        for(Integer number : numberSet) {
            sb.append(number);
            if(numberSet.size() > count) {
                sb.append(':');
            }
            count++;
        }
        System.out.println(sb);
        Store.writeNumbers(sb.toString());
    }

    @FXML
    void initialize() {

        countField.setText("0");
        gridLottery.getColumnConstraints().clear();
        gridLottery.getRowConstraints().clear();
        int columnNumber = 8;
        for (int i = 1; i <= 90; i++) {
            CheckBox cb = new CheckBox(String.valueOf(i));
            cb.setPrefWidth(60);
            cb.setPrefHeight(30);
            cb.setOnAction(this::handlerCheckBoxAction);
            
            int column = (i-1) % columnNumber;
            int row = (i-1) / columnNumber;
            gridLottery.add(cb, column, row);

        }
    }
    private void handlerCheckBoxAction(ActionEvent event) {
        CheckBox source = (CheckBox) event.getSource();
        int selectedNumber = Integer.parseInt(source.getText());

        boolean selected = source.isSelected();

        if(selected) {
            if(numberSet.size() < 5) {
                numberSet.add(selectedNumber);
            }else {
                source.setSelected(false);
            }
        } else {
            numberSet.remove(selectedNumber);
        }
        System.out.println(numberSet);
        int count = numberSet.size();
        countField.setText(String.valueOf(count));
    }

}
