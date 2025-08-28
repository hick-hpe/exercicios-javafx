import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.geometry.Pos;
import javafx.stage.Stage;

public class Exercicio03 extends Application {

    @Override
    public void start(Stage stage) {
        HBox hBox = new HBox();
        Button btnNovo = new Button("Novo");
        Button btnAbrir = new Button("Abrir");
        Button btnSalvar = new Button("Salvar");
        
        hBox.getChildren().addAll(btnNovo, btnAbrir, btnSalvar);

        // cena
        Scene scene = new Scene(hBox, 400, 200);
        stage.setTitle("Janela");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
