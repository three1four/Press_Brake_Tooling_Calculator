import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javax.swing.*;

public class gui    extends Application
{
    public void start(Stage stage) throws Exception {
        VBox layout = new VBox();
        Scene scene = new Scene(layout, 500,500);
        stage.setTitle("TOOLING");
        stage.setScene(scene);
        stage.show();


    }
}
