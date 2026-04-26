public class LibroComedia extends Libro {

    private String tipoHumor;

    public LibroComedia(String autor, int numeroPaginas, String isbn, String tipoHumor) {
        super(autor, numeroPaginas, isbn);
        this.tipoHumor = tipoHumor;
    }

    @Override
    public String mostrarInfo() {
        return "COMEDIA | Autor: " + autor +
                " | Páginas: " + numeroPaginas +
                " | ISBN: " + isbn +
                " | Tipo de humor: " + tipoHumor;
    }
}