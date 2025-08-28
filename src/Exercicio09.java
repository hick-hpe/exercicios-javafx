import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class Exercicio09 extends Application {

    @Override
    public void start(Stage stage) {
        StackPane stack = new StackPane();
        stack.setPrefSize(600, 400);

        Image imagem = new Image("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSpO4bIZVp7VLRdC6Q_qdcF2gtJmXaq51ijNw&s");

        ImageView imageView = new ImageView(imagem);
        imageView.setFitWidth(600);
        imageView.setFitHeight(400);
        imageView.setPreserveRatio(false);

        Rectangle rect = new Rectangle(600, 400);
        rect.setFill(Color.rgb(0, 0, 0, 0.4)); 

        Label lblTitulo = new Label("Algum Texto");
        lblTitulo.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");

        // Adiciona na ordem: imagem, retângulo, label
        stack.getChildren().addAll(imageView, rect, lblTitulo);

        Scene scene = new Scene(stack);
        stage.setScene(scene);
        stage.setTitle("Exercicio 09 - StackPane");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
