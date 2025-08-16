
package thogakade;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import thogakade.ui.MainApp;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        MainApp root = new MainApp();
        Scene scene = new Scene(root, 950, 600);
        stage.setTitle("Thoga Kade - Shop Management System (Beginner)");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
