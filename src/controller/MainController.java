//ريم سعيد عبدالعزيز السرساوي
//220220656

package controller;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import model.Task;
import util.FileHandler;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class MainController {

    @FXML private ListView<Task> taskListView;
    @FXML private Label totalTasksLabel;
    @FXML private TextField titleField;
    @FXML private ComboBox<String> statusCombo;
    @FXML private TextField addedByField;
    @FXML private DatePicker datePicker;
    @FXML private TextArea resultArea;
    @FXML private VBox mainPane;

    private ObservableList<Task> taskList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        statusCombo.getItems().addAll("open", "closed");

        loadTasksFromFile();

        taskListView.setItems(taskList);

        updateTotalTasksLabel();

        taskListView.setCellFactory(lv -> new ListCell<Task>() {
            @Override
            protected void updateItem(Task task, boolean empty) {
                super.updateItem(task, empty);

                if (empty || task == null) {
                    setText(null);
                    setStyle("");
                } else {

                    setText(
                            "📌 " + task.getTitle() + "\n" +
                            "👤 " + task.getAddedBy() + "\n" +
                            "📅 " + task.getCreationDate() + "\n" +
                            "🔘 " + task.getStatus()
                    );

                    String color = task.getStatus().equalsIgnoreCase("open")
                            ? "#2ecc71"
                            : "#e74c3c";

                    setStyle(
                            "-fx-background-color: white;" +
                            "-fx-padding: 12;" +
                            "-fx-border-color: " + color + ";" +
                            "-fx-border-width: 2;" +
                            "-fx-border-radius: 10;" +
                            "-fx-background-radius: 10;" +
                            "-fx-font-size: 13px;"
                    );
                }
            }
        });
    }

    private void loadTasksFromFile() {
        taskList.setAll(FileHandler.loadTasks());
    }

    private void saveTasks() {
        FileHandler.saveTasks(new ArrayList<>(taskList));
    }

    private void updateTotalTasksLabel() {
        totalTasksLabel.setText("Total Tasks: " + taskList.size());
    }

    private void clearInputs() {
        titleField.clear();
        statusCombo.setValue(null);
        addedByField.clear();
        datePicker.setValue(null);
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    private void addTask() {

        String title = titleField.getText().trim();
        String status = statusCombo.getValue();
        String user = addedByField.getText().trim();
        LocalDate date = datePicker.getValue();

        if (title.isEmpty() || status == null || user.isEmpty() || date == null) {
            showAlert("Error", "Please fill all fields!");
            return;
        }

        Task t = new Task(title, status, user, date);

        taskList.add(t);

        saveTasks();

        clearInputs();

        updateTotalTasksLabel();

        showAlert("Success", "Task added!");
    }

     @FXML
    private void viewTasksByUser() {

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("User Filter");

        Optional<String> res = dialog.showAndWait();

        res.ifPresent(user -> {

            List<Task> filtered = taskList.stream()
                    .filter(t -> t.getAddedBy().equalsIgnoreCase(user))
                    .collect(Collectors.toList());

            resultArea.setText(filtered.toString());
        });
    }

   @FXML
    private void showEarliestFourTasks() {

        List<Task> list = taskList.stream()
                .limit(4)
                .collect(Collectors.toList());

        resultArea.setText(list.toString());
    }

     @FXML
    private void findSpecialTasks() {

        List<Task> list = taskList.stream()
                .filter(t -> t.getTitle().toLowerCase().startsWith("a")
                        && t.getTitle().length() == 7)
                .collect(Collectors.toList());

        resultArea.setText(list.toString());
    }

     @FXML
    private void showMostActiveContributor() {

        if (taskList.isEmpty()) {
            resultArea.setText("No data");
            return;
        }

        Map<String, Long> map = taskList.stream()
                .collect(Collectors.groupingBy(Task::getAddedBy, Collectors.counting()));

        String user = Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getKey();

        resultArea.setText("Most Active: " + user);
    }

    @FXML
    private void countOpenClosedTasks() {

        long open = taskList.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase("open"))
                .count();

        long closed = taskList.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase("closed"))
                .count();

        resultArea.setText("Open: " + open + "\nClosed: " + closed);
    }

    @FXML
    private void countTasksByUser() {

        TextInputDialog dialog = new TextInputDialog();

        Optional<String> res = dialog.showAndWait();

        res.ifPresent(user -> {

            long count = taskList.stream()
                    .filter(t -> t.getAddedBy().equalsIgnoreCase(user))
                    .count();

            resultArea.setText("Tasks: " + count);
        });
    }

     @FXML
    private void showAbout() {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About System");
        alert.setHeaderText("Task Management System");

        alert.setContentText(
                "BY Reem Saeed Alsersawi\n" +
                "Programming 3 Lab\n" +
                "Assignment 2"
        );

        alert.showAndWait();
    }

     @FXML
    private void exitApplication() {
        Platform.exit();
    }

    @FXML
    private void refreshDisplay() {
        updateTotalTasksLabel();
        taskListView.refresh();
        resultArea.clear();
 
    }
    @FXML
private void changeFontStyle() {

    List<String> fonts = Arrays.asList("Arial", "Verdana", "Tahoma");

    ChoiceDialog<String> dialog = new ChoiceDialog<>("Arial", fonts);
    dialog.setTitle("Font");
    dialog.setHeaderText("Choose Font");

    Optional<String> res = dialog.showAndWait();

    res.ifPresent(font -> {
        mainPane.setStyle("-fx-font-family: '" + font + "';");
    });
}
}