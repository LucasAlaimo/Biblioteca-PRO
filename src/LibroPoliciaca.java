public class LibroPoliciaca extends Libro {

    private String trama;
    private String personaje;

    public LibroPoliciaca(String autor, int numeroPaginas, String isbn, String trama, String personaje) {
        super(autor, numeroPaginas, isbn);
        this.trama = trama;
        this.personaje = personaje;
    }

    @Override
    public String mostrarInfo() {
        return "POLICIACA | Autor: " + autor +
                " | Páginas: " + numeroPaginas +
                " | ISBN: " + isbn +
                " | Trama: " + trama +
                " | Personaje: " + personaje;
    }
}