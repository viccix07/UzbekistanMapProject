package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ColorMixer extends Application {
    @Override
    public void start(Stage stage) {
        double R = 0.16;
        double G = 0.17;
        double B = 0.44;
        Color mixedColor = new Color(R,G,B,1);
        Rectangle rectangle = new Rectangle(200, 200);
        rectangle.setFill(mixedColor);

        Text rLabel = new Text(String.format("R: %.3f", R));
        Text gLabel = new Text(String.format("G: %.3f", G));
        Text bLabel = new Text(String.format("B: %.3f", B));

        String hex = String.format("#%02X%02X%02X",
                (int)(R * 255), (int)(G * 255), (int)(B * 255));
        Text hexText = new Text(hex);
        hexText.setFont(Font.font("System", FontWeight.BOLD, 18));

        VBox vbox = new VBox(8);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.CENTER);
        vbox.getChildren().addAll(rectangle, rLabel, gLabel, bLabel, hexText);

        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("Problem 6");
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}