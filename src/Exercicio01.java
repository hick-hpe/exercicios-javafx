import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class Exercicio01 extends Application {
    @Override
    public void start(Stage stage) {
        // label
        String mensagem = "Layouts são classes do pacote\n";
        mensagem += "'javafx.scene.layout' que organizam e posicionam\n";
        mensagem += "componentes visuais (nós) dentro de uma\n";
        mensagem += "componentes visuais (nós) dentro de uma\n";
        mensagem += "interface de usuário";
        Label overlayLabel = new Label(mensagem);

        // StackPane e adiciona o label
        StackPane stackPane = new StackPane();
        stackPane.getChildren().addAll(overlayLabel);

        // cria a cena e inicia
        Scene scene = new Scene(stackPane, 400, 200);
        stage.setTitle("Janela");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}