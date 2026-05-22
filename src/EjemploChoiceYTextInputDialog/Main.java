package EjemploChoiceYTextInputDialog;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import EjemploChoiceYTextInputDialog.View.VistaTaquilla;
import EjemploChoiceYTextInputDialog.Control.ControlTaquilla;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // instanciamos la Vista
        VistaTaquilla vista = new VistaTaquilla();

        // instanciamos el controlador y le inyectamos la vista
        ControlTaquilla controlador = new ControlTaquilla(vista);

        // montamos todo en la ventana
        Scene scene = new Scene(vista.getRoot(), 350, 250);
        primaryStage.setTitle("Sistema de Boletos MVC");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}