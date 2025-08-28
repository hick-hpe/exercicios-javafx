import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.stage.Stage;

public class Exercicio11 extends Application {

    private int contador = 0;

    @Override
    public void start(Stage stage) {
        Label lblContador = new Label("Cliques: 0");

        Button btnContar = new Button("Contar Cliques");

        btnContar.setOnAction(e -> {
            contador++;
            lblContador.setText("Cliques: " + contador);
        });

        VBox vbox = new VBox(10, lblContador, btnContar);
        vbox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(vbox, 300, 150);
        stage.setTitle("Janela");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
