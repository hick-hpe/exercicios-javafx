import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class Exercicio10 extends Application {

    @Override
    public void start(Stage stage) {
        AnchorPane anchorPane = new AnchorPane();

        TextArea textArea = new TextArea();

        AnchorPane.setTopAnchor(textArea, 10.0);
        AnchorPane.setRightAnchor(textArea, 10.0);
        AnchorPane.setBottomAnchor(textArea, 10.0);
        AnchorPane.setLeftAnchor(textArea, 10.0);

        anchorPane.getChildren().add(textArea);

        Scene scene = new Scene(anchorPane, 500, 300);
        stage.setTitle("Janela");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
