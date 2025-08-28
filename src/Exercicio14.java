import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.control.Button;
import javafx.geometry.Pos;
import javafx.stage.Stage;

public class Exercicio14 extends Application {

    private Pane currentLayout;
    private VBox vbox;
    private HBox hbox;

    @Override
    public void start(Stage stage) {
        Button btn1 = new Button("Botão 1");
        Button btn2 = new Button("Botão 2");
        Button btn3 = new Button("Botão 3");

        vbox = new VBox(10, btn1, btn2, btn3);
        vbox.setAlignment(Pos.CENTER);

        hbox = new HBox(10, btn1, btn2, btn3);
        hbox.setAlignment(Pos.CENTER);

        currentLayout = (600 > 600) ? hbox : vbox;

        Scene scene = new Scene(currentLayout, 500, 300);

        scene.widthProperty().addListener((obs, oldVal, newVal) -> {
            double width = newVal.doubleValue();
            if (width < 600 && currentLayout != vbox) {
                switchLayout(scene, vbox);
            } else if (width >= 600 && currentLayout != hbox) {
                switchLayout(scene, hbox);
            }
        });

        stage.setScene(scene);
        stage.setTitle("Janela");
        stage.show();
    }

    private void switchLayout(Scene scene, Pane newLayout) {
        scene.setRoot(newLayout);
        currentLayout = newLayout;
    }

    public static void main(String[] args) {
        launch();
    }
}
