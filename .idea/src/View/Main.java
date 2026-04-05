package View; // ändra om din Main ligger i annan mapp

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        // Skapa canvas
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Starta game loop
        GameLoop loop = new GameLoop(gc);

        // Skapa scen
        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root);

        stage.setScene(scene);
        stage.setTitle("Battle of Kingdom");
        stage.show();

        loop.start();
    }

    public static void main(String[] args) {
        launch();
    }
}