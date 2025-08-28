import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.stage.Stage;

public class Exercicio12 extends Application {

    @Override
    public void start(Stage stage) {
        TextField txtNumero = new TextField();
        Label lblAviso = new Label();
        lblAviso.setStyle("-fx-text-fill: red;");
        
        txtNumero.textProperty().addListener((obs, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {  
                txtNumero.setText(oldValue);   
                lblAviso.setText("Apenas números");
            } else {
                lblAviso.setText(""); 
            }
        });

        VBox vbox = new VBox(10, txtNumero, lblAviso);
        vbox.setAlignment(Pos.CENTER);
        vbox.setMinWidth(200);

        Scene scene = new Scene(vbox, 300, 150);
        stage.setTitle("Janela");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
