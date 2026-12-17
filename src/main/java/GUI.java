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
    private final Label lengthMM = new Label();
    private final Label result = new Label();
    private final TextField length = new TextField();
    private final RadioButton button1 = new RadioButton("Undersize to nearest 5mm");
    private final int maxTooling = 100;
    public void start(Stage stage) {

        Label prompt = new Label("Enter Length (in): ");
        length.setMaxWidth(100);

        button1.setSelected(true);

        RadioButton button2 = new RadioButton("Exact Length");

        ToggleGroup grp = new ToggleGroup();
        button1.setToggleGroup(grp);
        button2.setToggleGroup(grp);
        button1.setSelected(true);


        grp.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            setResults();
        });

        VBox buttons = new VBox(10, button1, button2);

        Label conversion = new Label("Length in mm: ");


        Label tooling = new Label("Optimal Tooling: ");

        HBox hBox1 = new HBox(prompt, length, buttons);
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
            setResults();
        });


        Scene scene = new Scene(layout, 400, 200);
        stage.setTitle("TOOLING");
        stage.setOnCloseRequest(event -> Platform.exit());
        stage.centerOnScreen();
        stage.setAlwaysOnTop(true);
        stage.setScene(scene);
        stage.show();


    }

    void setResults() {

        if (!length.getText().isEmpty()) {
            try {
                float f = Float.parseFloat(length.getText());
                if (!Float.isFinite(f) || f <= 0 || f > 100) {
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


    }
}
