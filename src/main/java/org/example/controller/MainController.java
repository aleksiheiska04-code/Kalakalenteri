package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.model.Task;
import org.example.model.DataStore;

@SuppressWarnings({"unused"})
public class MainController {

    @FXML private TableView<Task> table;
    @FXML private TableColumn<Task, String> fishCol;
    @FXML private TableColumn<Task, String> lakeCol;
    @FXML private TableColumn<Task, Double> weightCol;

    @FXML private ComboBox<String> fishField;
    @FXML private ComboBox<String> lakeField;
    @FXML private TextField weightField;

    @FXML private TextField filterFish;
    @FXML private TextField filterLake;
    @FXML private TextField minWeight;
    @FXML private TextField maxWeight;

    private final ObservableList<Task> data = FXCollections.observableArrayList();
    private FilteredList<Task> filtered;

    @FXML
    public void initialize() {

        fishCol.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getFish()));
        lakeCol.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getLake()));
        weightCol.setCellValueFactory(d ->
                new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getWeight()));

        data.setAll(DataStore.load());
        filtered = new FilteredList<>(data, p -> true);
        table.setItems(filtered);

        updateSuggestions();

        Runnable filterLogic = () -> filtered.setPredicate(c -> {
            String f = filterFish.getText() == null ? "" : filterFish.getText().toLowerCase();
            String l = filterLake.getText() == null ? "" : filterLake.getText().toLowerCase();

            double min = parse(minWeight.getText(), 0);
            double max = parse(maxWeight.getText(), Double.MAX_VALUE);

            return c.getFish().toLowerCase().contains(f)
                    && c.getLake().toLowerCase().contains(l)
                    && c.getWeight() >= min
                    && c.getWeight() <= max;
        });

        filterFish.textProperty().addListener((a,b,c)->filterLogic.run());
        filterLake.textProperty().addListener((a,b,c)->filterLogic.run());
        minWeight.textProperty().addListener((a,b,c)->filterLogic.run());
        maxWeight.textProperty().addListener((a,b,c)->filterLogic.run());
    }

    private double parse(String s, double def) {
        try {
            if (s == null || s.isEmpty()) return def;
            return Double.parseDouble(s);
        } catch (Exception e) {
            return def;
        }
    }

    @FXML
    private void addTask() {
        try {
            String fish = fishField.getEditor().getText();
            String lake = lakeField.getEditor().getText();

            if (fish == null || fish.trim().isEmpty()) return;
            if (lake == null || lake.trim().isEmpty()) return;

            double weight = Double.parseDouble(weightField.getText());

            data.add(new Task(fish, lake, weight));
            DataStore.save(data);

            updateSuggestions();

            fishField.getEditor().clear();
            lakeField.getEditor().clear();
            weightField.clear();

        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }

    @FXML
    private void deleteTask() {
        Task t = table.getSelectionModel().getSelectedItem();
        if (t != null) {
            data.remove(t);
            DataStore.save(data);
            updateSuggestions();
        }
    }

    @FXML
    private void editTask() {
        Task selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/edit.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));

            EditController controller = loader.getController();
            controller.setTask(selected);

            stage.showAndWait();

            DataStore.save(data);
            table.refresh();
            updateSuggestions();

        } catch (Exception e) {
            System.out.println("Edit error");
        }
    }

    private void updateSuggestions() {
        fishField.getItems().clear();
        lakeField.getItems().clear();

        for (Task t : data) {
            if (!fishField.getItems().contains(t.getFish())) {
                fishField.getItems().add(t.getFish());
            }
            if (!lakeField.getItems().contains(t.getLake())) {
                lakeField.getItems().add(t.getLake());
            }
        }
    }
}