import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;



public class GUI extends Application {
    public void start(Stage stage) {

        Label prompt = new Label("Enter Length (in): ");
        TextField length = new TextField();
        length.setMaxWidth(100);
        Label result = new Label();
        Label conversion = new Label("Length in mm: ");
        Label lengthMM = new Label();

        Label tooling = new Label("Optimal Tooling: ");
        HBox hBox1 = new HBox(prompt, length);
        HBox hBox2 = new HBox(conversion, lengthMM);
        HBox hBox3 = new HBox(tooling, result);
        VBox layout = new VBox(hBox1, hBox2, hBox3);
        layout.setAlignment(Pos.BASELINE_CENTER);


        length.setOnKeyTyped(event -> {
            if (!length.getText().isEmpty() ){
                try {
                    calculate calc = new calculate(Float.parseFloat(length.getText()));
                    lengthMM.setText(String.valueOf(calculate.length));
                    String usedTools = calc.calculateDP();
                    result.setText(usedTools);
                } catch (NumberFormatException e) {
                    result.setText("Error, Not a Number");
                    lengthMM.setText("");
                }
            } else {
                result.setText("");
            }

        });

        Scene scene = new Scene(layout, 400,200);
        stage.setTitle("TOOLING");
        stage.setOnCloseRequest(event -> Platform.exit());
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();




    }
}
