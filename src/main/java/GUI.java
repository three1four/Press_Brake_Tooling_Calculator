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
    private final RadioButton button1 = new RadioButton("Set Tolerance (mm)");
    private final TextField tolerance = new TextField("5");
    private final Label lengthAct = new Label();
    private final int maxTooling = 100;

    public void start(Stage stage) {

        Label prompt = new Label("Enter Length (in): ");
        length.setMaxWidth(100);
        tolerance.setMaxWidth(50);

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

        Label conversion = new Label("Requested: ");

        Label target = new Label("Targeted Length: ");


        Label tooling = new Label("Optimal Tooling: ");


        HBox hBox1 = new HBox(prompt, length, buttons, tolerance);
        hBox1.setSpacing(10);

        HBox hBox2 = new HBox(conversion, lengthMM);
        hBox2.setSpacing(10);

        HBox hBox4 = new HBox(tooling, result);
        hBox4.setSpacing(10);

        HBox hBox3 = new HBox(target, lengthAct);

        VBox layout = new VBox(15, hBox1, hBox2, hBox3, hBox4);
        layout.setAlignment(Pos.TOP_LEFT);
        layout.setPadding(new Insets(10));

        length.textProperty().addListener((observable, oldValue, newValue) -> {
            setResults();
        });
        tolerance.textProperty().addListener((observable, oldValue, newValue) -> {
            setResults();
        });


        Scene scene = new Scene(layout, 550, 200);
        stage.setTitle("TOOLING");
        stage.setOnCloseRequest(event -> Platform.exit());
        stage.centerOnScreen();
        stage.setAlwaysOnTop(true);
        stage.setScene(scene);
        stage.show();


    }

    public void setResults() {
        tolerance.setVisible(button1.isSelected());
        if (!length.getText().isEmpty()) {
            try {
                float f = Float.parseFloat(length.getText());
                int tol = button1.isSelected() ? Integer.parseInt(tolerance.getText()) : 0;
                if (!Float.isFinite(f) || f <= 0 || f > maxTooling || tol < 0) {
                    throw new NumberFormatException();
                }
                calculate calc = new calculate(f, tol);
                lengthMM.setText(String.valueOf((calc.getLength())));
                String usedTools = calc.calculateDP();
                lengthAct.setText(String.valueOf(calc.getTarget()));
                result.setText(usedTools);

            } catch (NumberFormatException e) {
                result.setText("Invalid Input");
                lengthMM.setText("");
                lengthAct.setText("");
            }
        } else {
            result.setText("");
            lengthMM.setText("");
            lengthAct.setText("");
        }


    }
}
