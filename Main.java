import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Create a circle
        Circle circle = new Circle();
        circle.setCenterX(150);
        circle.setCenterY(150);
        circle.setRadius(60);
        circle.setFill(Color.WHITE);
        circle.setStroke(Color.BLACK);

        // When mouse is pressed -> circle becomes black
        circle.setOnMousePressed(e -> {
            circle.setFill(Color.BLACK);
        });

        // When mouse is released -> circle becomes white
        circle.setOnMouseReleased(e -> {
            circle.setFill(Color.WHITE);
        });


        Pane pane = new Pane();
        pane.getChildren().add(circle);


        Scene scene = new Scene(pane, 300, 300);
        stage.setTitle("Mouse Press Circle");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
