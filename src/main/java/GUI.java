import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;

import java.util.List;


public class GUI extends Application {
    private final Label lengthMM = new Label();
    private final Label result = new Label();
    private final TextField length = new TextField();
    private final RadioButton button1 = new RadioButton("Set Tolerance (mm)");
    private final TextField tolerance = new TextField("5");
    private final HBox rec = new HBox();

    private final Label lengthAct = new Label();
    private final int maxTooling = 100;

    private Stage stage;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        Label prompt = new Label("Enter Length (in): ");
        length.setMaxWidth(100);
        tolerance.setMaxWidth(50);

        RadioButton button2 = new RadioButton("Exact Length");

        ToggleGroup grp = new ToggleGroup();
        button1.setToggleGroup(grp);
        button2.setToggleGroup(grp);
        button1.setSelected(true);


        grp.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            setResults();
        });

        VBox buttons = new VBox(10, button1, button2);

        Label conversion = new Label("Requested (mm): ");

        Label target = new Label("Targeted Length (mm): ");


        Label tooling = new Label("Optimal Tooling (mm): ");

        tolerance.managedProperty().bind(tolerance.visibleProperty());



        HBox hBox1 = new HBox(prompt, length, buttons, tolerance);
        hBox1.setSpacing(10);

        HBox hBox2 = new HBox(conversion, lengthMM);
        hBox2.setSpacing(10);


        HBox hBox3 = new HBox(target, lengthAct);
        hBox3.setSpacing(10);

        HBox hBox4 = new HBox(tooling, result);
        hBox4.setSpacing(10);

        rec.setAlignment(Pos.CENTER);


        VBox layout = new VBox(15, hBox1, hBox2, hBox3, hBox4, rec );
        layout.setAlignment(Pos.TOP_LEFT);
        layout.setPadding(new Insets(10));

        length.textProperty().addListener((observable, oldValue, newValue) -> {
            setResults();
        });
        tolerance.textProperty().addListener((observable, oldValue, newValue) -> {
            setResults();
        });


        Scene scene = new Scene(layout);
        stage.setMinWidth(450);
        stage.setMinHeight(275);
        stage.setTitle("TOOLING");
        stage.setOnCloseRequest(event -> Platform.exit());
        stage.centerOnScreen();
        stage.setAlwaysOnTop(true);
        stage.setScene(scene);
        stage.show();


    }
    public void rectangles (List <Integer> toolOut) {
        rec.getChildren().clear();
        rec.setSpacing(1);
        for(int tool: toolOut) {

            Rectangle rectangle = new Rectangle(tool*0.5, 40, Color.STEELBLUE);
            StackPane stack = new StackPane(rectangle);

            if ((tool >= 50)) {
                Label toolSize = new Label(String.valueOf(tool));
                toolSize.setTextFill(Color.WHITE);
                stack.getChildren().add(toolSize);

            }

            Tooltip.install(stack, new Tooltip(tool + "mm"));

            rec.getChildren().add(stack);

        }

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
                rectangles(calc.getToolOut());

            } catch (NumberFormatException e) {
                result.setText("Invalid Input");
                lengthMM.setText("");
                lengthAct.setText("");
                rec.getChildren().clear();

            }
        } else {
            result.setText("");
            lengthMM.setText("");
            lengthAct.setText("");
            rec.getChildren().clear();

        }

        stage.sizeToScene();

    }

}
