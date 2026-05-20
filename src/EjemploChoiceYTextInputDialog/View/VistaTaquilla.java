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

    public VistaTaquilla() {
        root = new BorderPane();
        construirInterfaz();
    }

    private void construirInterfaz() {
        btnVenderBoleto = new Button("Nueva Venta de Boleto");

        Label lblTitulo = new Label("Taquilla Central");
        lblTitulo.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        lblTicketSalida = new Label("Esperando próxima venta...");
        lblTicketSalida.setStyle("-fx-border-color: gray; -fx-padding: 10px; -fx-background-color: #f4f4f4;");

        VBox panelCentral = new VBox(15);
        panelCentral.setAlignment(Pos.CENTER);
        panelCentral.getChildren().add(lblTicketSalida);

        VBox panelInferior = new VBox();
        panelInferior.setAlignment(Pos.CENTER);
        panelInferior.setPadding(new Insets(10));
        panelInferior.getChildren().add(btnVenderBoleto);

        root.setPadding(new Insets(15));
        root.setTop(lblTitulo);
        BorderPane.setAlignment(lblTitulo, Pos.CENTER);
        root.setCenter(panelCentral);
        root.setBottom(panelInferior);
    }

    // Métodos para que el Controlador pueda interactuar con la Vista
    public BorderPane getRoot() { return root; }
    public Button getBtnVenderBoleto() { return btnVenderBoleto; }
    public void setMensajeTicket(String mensaje) { lblTicketSalida.setText(mensaje); }
}