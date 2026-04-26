public class LibroTerror extends Libro {

    private double calificacion;

    public LibroTerror(String autor, int numeroPaginas, String isbn, double calificacion) {
        super(autor, numeroPaginas, isbn);
        this.calificacion = calificacion;
    }

    @Override
    public String mostrarInfo() {
        return "TERROR | Autor: " + autor +
                " | Páginas: " + numeroPaginas +
                " | ISBN: " + isbn +
                " | Calificación: " + calificacion;
    }
}