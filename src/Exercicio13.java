import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.stage.Stage;

public class Exercicio13 extends Application {

    private static final int MAX_CHARS = 140;

    @Override
    public void start(Stage stage) {
        TextArea textArea = new TextArea();
        Label lblContador = new Label("0/" + MAX_CHARS);

        textArea.textProperty().addListener((obs, oldText, newText) -> {
            if (newText.length() > MAX_CHARS) {
                textArea.setText(oldText);
            } else {
                lblContador.setText(newText.length() + "/" + MAX_CHARS);
            }
        });

        VBox vbox = new VBox(10, textArea, lblContador);
        vbox.setAlignment(Pos.CENTER);
        vbox.setMinWidth(300);
        textArea.setWrapText(true);

        Scene scene = new Scene(vbox, 400, 300);
        stage.setTitle("Janela");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
