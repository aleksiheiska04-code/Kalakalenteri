package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.model.Task;

@SuppressWarnings("unused")
public class EditController {

    @FXML private TextField fishField;
    @FXML private TextField lakeField;
    @FXML private TextField weightField;

    private Task task;

    public void setTask(Task task) {
        this.task = task;
        fishField.setText(task.getFish());
        lakeField.setText(task.getLake());
        weightField.setText(String.valueOf(task.getWeight()));
    }

    @FXML
    private void save() {
        try {
            task.setFish(fishField.getText());
            task.setLake(lakeField.getText());
            task.setWeight(Double.parseDouble(weightField.getText()));

            Stage stage = (Stage) fishField.getScene().getWindow();
            stage.close();

        } catch (Exception e) {
            System.out.println("Edit error");
        }
    }
}