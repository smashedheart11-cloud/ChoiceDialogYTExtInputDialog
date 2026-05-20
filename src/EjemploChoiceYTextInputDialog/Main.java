package EjemploChoiceYTextInputDialog;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import EjemploChoiceYTextInputDialog.View.VistaTaquilla;
import EjemploChoiceYTextInputDialog.Control.ControlTaquilla;

import javax.naming.ldap.Control;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. Instanciamos la Vista
        VistaTaquilla vista = new VistaTaquilla();

        // 2. Instanciamos el Controlador y le inyectamos la Vista
        ControlTaquilla controlador = new ControlTaquilla(vista);

        // 3. Montamos todo en la ventana
        Scene scene = new Scene(vista.getRoot(), 350, 250);
        primaryStage.setTitle("Sistema de Boletos MVC");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}