package EjemploChoiceYTextInputDialog.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class VistaTaquilla {
    private BorderPane root;
    private Button btnVenderBoleto;
    private Label lblTicketSalida;

    //al llamar el constructor se crea un border pane y se llama al método para construir la ventana principal automáticamente
    public VistaTaquilla() {
        root = new BorderPane();
        construirInterfaz();
    }

    private void construirInterfaz() {
        //el boton que abrirá el primer choice dialog
        btnVenderBoleto = new Button("Nueva Venta de Boleto");

        //label para ponerle titulo a esta ventana principal y le ponemos fuente
        Label lblTitulo = new Label("Taquilla Central");
        lblTitulo.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        //label llamado ticket que eventualmente será rremplazado por las selecciones de los dialog
        lblTicketSalida = new Label("Esperando próxima venta...");
        lblTicketSalida.setStyle("-fx-border-color: gray; -fx-padding: 10px; -fx-background-color: #f4f4f4;");

        //un primer vbox para poner el ticket en el centro del todo
        VBox panelCentral = new VBox(15);
        panelCentral.setAlignment(Pos.CENTER);
        panelCentral.getChildren().add(lblTicketSalida);

        //otro vbox para poner el botón también en el centro pero abajo del ticket automáticamente poniendole insets para separarlos
        VBox panelInferior = new VBox();
        panelInferior.setAlignment(Pos.CENTER);
        panelInferior.setPadding(new Insets(10));
        panelInferior.getChildren().add(btnVenderBoleto);

        //le asignamos todo lo creado anteriormente al borderpane
        root.setPadding(new Insets(15));
        root.setTop(lblTitulo);
        BorderPane.setAlignment(lblTitulo, Pos.CENTER);
        root.setCenter(panelCentral);
        root.setBottom(panelInferior);
    }

    //métodos para que el controlador pueda interactuar con la Vista
    public BorderPane getRoot() { return root; }
    public Button getBtnVenderBoleto() { return btnVenderBoleto; }
    public void setMensajeTicket(String mensaje) { lblTicketSalida.setText(mensaje); }
}