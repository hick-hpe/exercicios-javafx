import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.stage.Stage;

public class Exercicio06 extends Application {

    @Override
    public void start(Stage stage) {
        // Layout principal
        BorderPane borderPane = new BorderPane();

        // top
        HBox toolbar = new HBox(10);
        toolbar.setPadding(new Insets(10));
        toolbar.setAlignment(Pos.CENTER);
        Button btnNovo = new Button("Novo");
        Button btnAbrir = new Button("Abrir");
        Button btnSalvar = new Button("Salvar");
        toolbar.getChildren().addAll(btnNovo, btnAbrir, btnSalvar);
        borderPane.setTop(toolbar);

        // center
        Label conteudo = new Label("Conteúdo principal vai aqui.");
        BorderPane.setAlignment(conteudo, Pos.CENTER);
        borderPane.setCenter(conteudo);
        

        // left
        VBox leftBox = new VBox(10);
        leftBox.setPadding(new Insets(10));
        leftBox.setAlignment(Pos.TOP_CENTER);
        Button btnBotao1 = new Button("Botao1");
        Button btnBotao2 = new Button("Botao2");
        Button btnBotao3 = new Button("Botao3");
        leftBox.getChildren().addAll(btnBotao1, btnBotao2, btnBotao3);

        btnBotao1.setOnAction(e -> {
            conteudo.setText(btnBotao1.getText());
        });

        btnBotao2.setOnAction(e -> {
            conteudo.setText(btnBotao2.getText());
        });

        btnBotao3.setOnAction(e -> {
            conteudo.setText(btnBotao3.getText());
        });

        borderPane.setLeft(leftBox);

        // bottom
        Label lblStatus = new Label("Status: Running");
        borderPane.setBottom(lblStatus);

        // cena
        Scene scene = new Scene(borderPane, 500, 300);
        stage.setTitle("Exercicio 05 - BorderPane Example");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
