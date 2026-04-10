package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ProfileCard extends Application {
    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();

        HBox topBar = new HBox();
        topBar.setPadding(new Insets(12));
        topBar.setStyle("-fx-background-color: #2C3E50;");

        Label nameLabel = new Label("Victor Sage");
        nameLabel.setTextFill(Color.WHITE);
        nameLabel.setFont(Font.font("System", FontWeight.BOLD, 16));

        topBar.getChildren().add(nameLabel);
        root.setTop(topBar);

        GridPane centerGrid = new GridPane();
        centerGrid.setHgap(10);
        centerGrid.setVgap(10);
        centerGrid.setPadding(new Insets(20));

        centerGrid.add(new Label("Department:"), 0, 0);
        centerGrid.add(new Label("Computer Science"), 1, 0);

        centerGrid.add(new Label("Year:"), 0, 1);
        centerGrid.add(new Label("Sophomore"), 1, 1);

        centerGrid.add(new Label("GPA:"), 0, 2);
        centerGrid.add(new Label("3.95"), 1, 2);

        root.setCenter(centerGrid);

        Label footerLabel = new Label("New Uzbekistan University");
        footerLabel.setPadding(new Insets(8));
        footerLabel.setMaxWidth(Double.MAX_VALUE);
        footerLabel.setAlignment(Pos.CENTER);
        footerLabel.setStyle("-fx-background-color: #ECF0F1; -fx-font-size: 13;");

        root.setBottom(footerLabel);

        Scene scene = new Scene(root, 400, 250);
        stage.setTitle("Problem 7");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}