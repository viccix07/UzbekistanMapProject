import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KeyLogger extends Application {
    @Override
    public void start(Stage stage) {
        TextField input = new TextField();
        TextArea log = new TextArea();
        log.setEditable(false);
        log.setPrefRowCount(5);
        Button clear = new Button("Clear Log");
        input.setOnKeyPressed(e -> {
            log.appendText(String.format(
                    "PRESSED | Code: %s | Shift: %b | Ctrl: %b%n",
                    e.getCode(), e.isShiftDown(), e.isControlDown()));
        });
        input.setOnKeyReleased(e -> {
            log.appendText(String.format(
                    "RELEASED | Code: %s%n",
                    e.getCode()));
        });

        input.setOnKeyTyped(e -> {
            log.appendText(String.format(
                    "TYPED | Char: %s%n",
                    e.getCharacter()));
        });

        clear.setOnAction(e -> log.clear());
        VBox root = new VBox(10, input, log, clear);
        root.setPadding(new Insets(20));
        Scene scene = new Scene(root, 420, 320);
        stage.setTitle("Key Logger");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}