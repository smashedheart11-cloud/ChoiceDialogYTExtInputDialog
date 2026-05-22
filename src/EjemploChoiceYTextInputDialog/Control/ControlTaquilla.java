package EjemploChoiceYTextInputDialog.Control;

import EjemploChoiceYTextInputDialog.Model.Pelicula;
import EjemploChoiceYTextInputDialog.View.VistaTaquilla;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class ControlTaquilla implements EventHandler<ActionEvent> {

    private VistaTaquilla vista;
    private List<Pelicula> cartelera;

    //el controlador recibe la vista para poder manipularla
    public ControlTaquilla(VistaTaquilla vista) {
        this.vista = vista;

        // simulación de datos (en un sistema real esto viene de una base de datis o de archivos)
        this.cartelera = new ArrayList<>();
        cartelera.add(new Pelicula("Dune: Parte Dos", "Ciencia ficción"));
        cartelera.add(new Pelicula("Oppenheimer", "Historia"));
        cartelera.add(new Pelicula("Spider-Man", "Superheroes"));
        cartelera.add(new Pelicula("Project Hail Mary", "Ciencia ficción"));

        //aquí conectamos explícitamente el evento al botón de la vista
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
        //creamos el dialog para elegir la pelicula
        ChoiceDialog<Pelicula> dialogPelicula = new ChoiceDialog<>(cartelera.get(0), cartelera);
        dialogPelicula.setTitle("Paso 1: Película");
        dialogPelicula.setHeaderText("Seleccione la función");
        dialogPelicula.setContentText("Peliculas:");

        //bloque de código para cambiar el icono que se puede aplicar a los otros dialog
        Image imgIcono = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/icono_cine.png")));
        ImageView iconoPersonalizado = new ImageView(imgIcono);
        iconoPersonalizado.setFitHeight(48);
        iconoPersonalizado.setFitWidth(48);
        iconoPersonalizado.setPreserveRatio(true);

        dialogPelicula.setGraphic(iconoPersonalizado);

        Optional<Pelicula> resultadoPelicula = dialogPelicula.showAndWait();

        if (resultadoPelicula.isPresent()) {
            Pelicula peliculaElegida = resultadoPelicula.get();

            //creacion del segundo dialog para elegir la hora, misma logica exacta
            ChoiceDialog<String> dialogHora = new ChoiceDialog<>("No seleccionada", "3:30 pm", "5:00 pm", "8 pm");
            dialogHora.setTitle("Paso 2: Hora");
            dialogHora.setHeaderText("Seleccione la hora de la función");
            dialogHora.setContentText("Elija una hora");

            Image imgIcono2 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/icono_reloj.png")));
            ImageView iconoPersonalizado2 = new ImageView(imgIcono2);
            iconoPersonalizado2.setFitHeight(48);
            iconoPersonalizado2.setFitWidth(48);
            iconoPersonalizado2.setPreserveRatio(true);

            dialogHora.setGraphic(iconoPersonalizado2);

            Optional<String> resultadoHora = dialogHora.showAndWait();

            if (resultadoHora.isPresent()) {
                //aqui entra el textInput, para meter el nombre manualmente
                TextInputDialog dialogNombre = new TextInputDialog("Sin nombre especificado");
                dialogNombre.setTitle("Paso 3: Cliente");
                dialogNombre.setHeaderText("Datos del boleto");
                dialogNombre.setContentText("Su nombre:");

                Image imgIcono3 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/icono_persona.png")));
                ImageView iconoPersonalizado3 = new ImageView(imgIcono3);
                iconoPersonalizado3.setFitHeight(48);
                iconoPersonalizado3.setFitWidth(48);
                iconoPersonalizado3.setPreserveRatio(true);

                dialogNombre.setGraphic(iconoPersonalizado3);

                Optional<String> resultadoNombre = dialogNombre.showAndWait();

                if (resultadoNombre.isPresent()) {
                    //metemos todo lo que seleccionaron en un mensaje
                    String ticketFinal = "🎫 TICKET CONFIRMADO 🎫\n" +
                            "Cliente: " + resultadoNombre.get() + "\n" +
                            "Película: " + peliculaElegida.getTitulo() + "\n" +
                            "Género: " + peliculaElegida.getGenero() + "\n" +
                            "Hora: " + resultadoHora.get();
                    //mandamos actualizar la vista
                    vista.setMensajeTicket(ticketFinal);
                } else {
                    vista.setMensajeTicket("Venta cancelada en captura de nombre.");
                }
            } else {
                vista.setMensajeTicket("Venta cancelada en selección de hora");
            }
        } else {
            vista.setMensajeTicket("Venta cancelada en selección de película");
        }
    }
}
