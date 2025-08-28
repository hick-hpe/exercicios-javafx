import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.geometry.Insets;
import javafx.stage.Stage;

public class Exercicio07 extends Application {

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        Label lblNome = new Label("Nome:");
        TextField txtNome = new TextField();

        Label lblEmail = new Label("E-mail:");
        TextField txtEmail = new TextField();

        Label lblTelefone = new Label("Telefone:");
        TextField txtTelefone = new TextField();

        Label lblCidade = new Label("Cidade:");
        TextField txtCidade = new TextField();

        grid.add(lblNome, 0, 0);
        grid.add(txtNome, 1, 0);
        grid.add(lblEmail, 0, 1);
        grid.add(txtEmail, 1, 1);
        grid.add(lblTelefone, 0, 2);
        grid.add(txtTelefone, 1, 2);
        grid.add(lblCidade, 0, 3);
        grid.add(txtCidade, 1, 3);

        // Cena
        Scene scene = new Scene(grid, 400, 250);
        stage.setTitle("Formulário com GridPane");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
