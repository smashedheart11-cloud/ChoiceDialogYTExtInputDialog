package EjemploChoiceYTextInputDialog.Control;

import EjemploChoiceYTextInputDialog.Model.Pelicula;
import EjemploChoiceYTextInputDialog.View.VistaTaquilla;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.TextInputDialog;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ControlTaquilla implements EventHandler<ActionEvent> {

    private VistaTaquilla vista;
    private List<Pelicula> cartelera;

    // El controlador recibe la vista para poder manipularla
    public ControlTaquilla(VistaTaquilla vista) {
        this.vista = vista;

        // Simulación de datos (En un sistema real esto viene de BD o de archivos como tu FileManager)
        this.cartelera = new ArrayList<>();
        cartelera.add(new Pelicula("Dune: Parte Dos", "Ciencia ficción"));
        cartelera.add(new Pelicula("Oppenheimer", "Historia"));
        cartelera.add(new Pelicula("Spider-Man", "Superheroes"));
        cartelera.add(new Pelicula("Project Hail Mary", "Ciencia ficción"));

        // Aquí conectamos explícitamente el evento al botón de la vista
        this.vista.getBtnVenderBoleto().setOnAction(this);
    }

    @Override
    public void handle(ActionEvent event) {
        // Validamos origen del evento
        if (event.getSource() == vista.getBtnVenderBoleto()) {
            ejecutarFlujoVenta();
        }
    }

    private void ejecutarFlujoVenta() {
        ChoiceDialog<Pelicula> dialogPelicula = new ChoiceDialog<>(cartelera.get(0), cartelera);
        dialogPelicula.setTitle("Paso 1: Película");
        dialogPelicula.setHeaderText("Seleccione la función");
        dialogPelicula.setContentText("Película:");

        Optional<Pelicula> resultadoPelicula = dialogPelicula.showAndWait();

        if (resultadoPelicula.isPresent()) {
            Pelicula peliculaElegida = resultadoPelicula.get();

            TextInputDialog dialogNombre = new TextInputDialog();
            dialogNombre.setTitle("Paso 2: Cliente");
            dialogNombre.setHeaderText("Datos del boleto");
            dialogNombre.setContentText("Ingrese el nombre del cliente:");

            Optional<String> resultadoNombre = dialogNombre.showAndWait();

            if (resultadoNombre.isPresent()) {
                String ticketFinal = "🎫 TICKET CONFIRMADO 🎫\n" +
                        "Cliente: " + resultadoNombre.get() + "\n" +
                        "Película: " + peliculaElegida.getTitulo() + "\n" +
                        "Género: " + peliculaElegida.getGenero();
                // Mandamos actualizar la vista
                vista.setMensajeTicket(ticketFinal);
            } else {
                vista.setMensajeTicket("Venta cancelada en captura de nombre.");
            }
        } else {
            vista.setMensajeTicket("Venta cancelada en selección de película.");
        }
    }
}