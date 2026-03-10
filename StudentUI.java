package ui;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleDoubleProperty;

import model.Student;

/**
 * JavaFX-based Student UI.
 * Requires JavaFX SDK on the module path when compiling and running.
 */
public class StudentUI extends Application {

    @Override
    public void start(Stage stage) {
        TableView<Student> table = new TableView<>();

        TableColumn<Student, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getName()));

        TableColumn<Student, String> deptCol = new TableColumn<>("Department");
        deptCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDepartment()));

        TableColumn<Student, Number> percentCol = new TableColumn<>("Percentage");
        percentCol.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getPercentage()));

        table.getColumns().addAll(nameCol, deptCol, percentCol);

        ObservableList<Student> data = FXCollections.observableArrayList(
                new Student(101, "Alice", "CSE", 82),
                new Student(102, "Bob", "ECE", 65),
                new Student(103, "Charlie", "CSE", 74),
                new Student(104, "David", "MECH", 45),
                new Student(105, "Eva", "IT", 90)
        );

        table.setItems(data);

        Button highBtn = new Button("Show High Performers");
        highBtn.setOnAction(e -> table.setItems(data.filtered(s -> s.getPercentage() > 70)));

        Button resetBtn = new Button("Reset");
        resetBtn.setOnAction(e -> table.setItems(data));

        HBox controls = new HBox(10, highBtn, resetBtn);
        VBox root = new VBox(10, table, controls);
        root.setPadding(new Insets(10));

        stage.setScene(new Scene(root, 600, 400));
        stage.setTitle("Student Performance");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
