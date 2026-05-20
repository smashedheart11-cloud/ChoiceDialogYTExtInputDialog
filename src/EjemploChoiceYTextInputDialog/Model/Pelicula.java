package EjemploChoiceYTextInputDialog.Model;

public class Pelicula {
    private String titulo;
    private String genero;

    public Pelicula(String titulo, String genero) {
        this.titulo = titulo;
        this.genero = genero;
    }

    public String getTitulo() { return titulo; }
    public String getGenero() { return genero; }

    // Esto es lo que el ChoiceDialog mostrará visualmente en la lista
    @Override
    public String toString() {
        return titulo + " (" + genero + ")";
    }
}