import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class Exercicio04 extends Application {

    @Override
    public void start(Stage stage) {
        VBox vBox = new VBox();
        vBox.setSpacing(10);

        HBox hBox = new HBox();
        hBox.setSpacing(10);
        Button btnNovo = new Button("Novo");
        Button btnAbrir = new Button("Abrir");
        Button btnSalvar = new Button("Salvar");

        hBox.getChildren().addAll(btnNovo, btnAbrir, btnSalvar);

        Label conteudo = new Label("Este é o conteúdo principal da aplicação.");

        vBox.getChildren().addAll(hBox, conteudo);

        Scene scene = new Scene(vBox, 400, 200);
        stage.setTitle("Janela com Toolbar");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
