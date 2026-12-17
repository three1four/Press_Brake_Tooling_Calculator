import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;



public class GUI extends Application {
    static Label lengthMM = new Label();
    static Label result = new Label();

    public void start(Stage stage) {

        Label prompt = new Label("Enter Length (in): ");
        TextField length = new TextField();
        length.setMaxWidth(100);

        RadioButton button1 = new RadioButton("Undersize to nearest 5mm");
        button1.setSelected(true);
        button1.setLineSpacing(200);

        RadioButton button2 = new RadioButton("Exact Length");
        button2.setLineSpacing(400);

        ToggleGroup grp = new ToggleGroup();
        button1.setToggleGroup(grp);
        button2.setToggleGroup(grp);
        button1.setSelected(true);

        VBox buttons = new VBox(button1, button2);

        Label conversion = new Label("Length in mm: ");


        Label tooling = new Label("Optimal Tooling: ");

        HBox hBox1 = new HBox(prompt, length, buttons );
        hBox1.setSpacing(10);

        HBox hBox2 = new HBox(conversion, lengthMM);
        hBox2.setSpacing(10);
        hBox2.setPadding(new Insets(5));

        HBox hBox3 = new HBox(tooling, result);
        hBox3.setSpacing(10);

        VBox layout = new VBox(hBox1, hBox2, hBox3);
        layout.setAlignment(Pos.TOP_LEFT);
        layout.setPadding(new Insets(10));

        length.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.isEmpty()){
                try {
                    float f = Float.parseFloat(newValue);
                    if (f < 0) {
                        throw new NumberFormatException();
                    }
                    calculate calc = new calculate(f, button1.isSelected());
                    lengthMM.setText(String.valueOf(calc.getLength()));
                    String usedTools = calc.calculateDP();
                    result.setText(usedTools);
                } catch (NumberFormatException e) {
                    result.setText("Invalid Input");
                    lengthMM.setText("");
                }
            } else {
                result.setText("");
                lengthMM.setText("");
            }

        });

        Scene scene = new Scene(layout, 400,200);
        stage.setTitle("TOOLING");
        stage.setOnCloseRequest(event -> Platform.exit());
        stage.centerOnScreen();
        stage.setAlwaysOnTop(true);
        stage.setScene(scene);
        stage.show();




    }

}
