package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.w3c.dom.*;


public class TrafficLight extends Application {
    @Override
    public void start(Stage stage) {
        VBox vbox =new VBox(5);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(20));

        Circle red = new Circle(30, Color.RED);
        Circle yellow = new Circle(30, Color.YELLOW);
        Circle green = new Circle(30, Color.GREEN);

        green.setStroke(Color.DARKGRAY);
        red.setStroke(Color.DARKGRAY);
        yellow.setStroke(Color.DARKGRAY);

        green.setStrokeWidth(2);
        red.setStrokeWidth(2);
        yellow.setStrokeWidth(2);

        red.setOpacity(1.0);
        green.setOpacity(0.3);
        yellow.setOpacity(0.3);

        Text text = new Text("Stop");
        text.setFont(Font.font("System", FontWeight.BOLD, 18));
        vbox.getChildren().addAll(red, yellow, green, text);
        Scene scene = new Scene(vbox, 300, 300);

        scene.setFill(Color.DARKGRAY);
        stage.setScene(scene);
        stage.setTitle("Problem 5");
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
