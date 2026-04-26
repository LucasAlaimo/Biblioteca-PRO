import java.io.Serializable;

public abstract class Libro implements Serializable {

    protected String autor;
    protected int numeroPaginas;
    protected String isbn;

    public Libro(String autor, int numeroPaginas, String isbn) {
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.isbn = isbn;
    }

    public String getAutor() {
        return autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public String getIsbn() {
        return isbn;
    }

    public abstract String mostrarInfo();
}