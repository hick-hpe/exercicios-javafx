import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.HPos;
import javafx.stage.Stage;

public class Exercicio08 extends Application {

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        Label lblObs = new Label("Observações:");
        TextArea txtObs = new TextArea();
        txtObs.setPrefRowCount(5);

        grid.add(lblObs, 0, 0);

        // coluna 0, linha 1, colSpan 2, rowSpan 1
        grid.add(txtObs, 0, 1, 2, 1);

        // Botão "Salvar" alinhado à direita usando HBox
        Button btnSalvar = new Button("Salvar");
        HBox hboxBtn = new HBox(btnSalvar);
        hboxBtn.setAlignment(Pos.CENTER_RIGHT);

        // Adiciona o HBox na posição (0,2), com colSpan 2
        grid.add(hboxBtn, 0, 2, 2, 1);

        // Cena
        Scene scene = new Scene(grid, 400, 250);
        stage.setTitle("Exercicio 08 - GridPane com Span");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
