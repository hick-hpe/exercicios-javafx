import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.geometry.Pos;
import javafx.stage.Stage;

public class Exercicio02 extends Application {

    @Override
    public void start(Stage stage) {
        // vBox layout
        VBox vbox = new VBox();
        vbox.setSpacing(10);
        vbox.setAlignment(Pos.CENTER);

        // componentes
        Label lblUsername = new Label("Username");
        TextField txtUsername = new TextField();
        Label lblSenha = new Label("Senha");
        TextField txtSenha = new TextField();
        Button btnEnviar = new Button("Entrar");

        // adicionar ao VBox
        vbox.getChildren().addAll(lblUsername, txtUsername, lblSenha, txtSenha, btnEnviar);

        // cena
        Scene scene = new Scene(vbox, 400, 200);
        stage.setTitle("Janela");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
