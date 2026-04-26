import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Catalogo implements Serializable {

    private List<Libro> libros;
    private int capacidad;

    public Catalogo(int capacidad) {
        this.capacidad = capacidad;
        this.libros = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) throws ExcepcionCatalogoLleno {

        if (libros.size() >= capacidad) {
            throw new ExcepcionCatalogoLleno("No hay espacio en el catálogo para agregar más libros.");
        }

        for (Libro l : libros) {
            if (l.getIsbn().equalsIgnoreCase(libro.getIsbn())) {
                System.out.println("El libro ya existe en el catálogo.");
                return;
            }
        }

        libros.add(libro);
    }

    public Libro buscarPorISBN(String isbn) throws ExcepcionLibroNoEncontrado {

        for (Libro libro : libros) {
            if (libro.getIsbn().equalsIgnoreCase(isbn)) {
                return libro;
            }
        }

        throw new ExcepcionLibroNoEncontrado("No existe ningún libro con ese ISBN en el catálogo.");
    }

    public void eliminarLibro(String isbn) throws ExcepcionLibroNoEncontrado {
        Libro libro = buscarPorISBN(isbn);
        libros.remove(libro);
    }

    public void mostrarLibros() {

        if (libros.isEmpty()) {
            System.out.println("El catálogo está vacío.");
            return;
        }

        for (Libro libro : libros) {
            System.out.println(libro.mostrarInfo());
        }
    }

    public int consultarNumeroLibros() {
        return libros.size();
    }

    public int getCapacidad() {
        return capacidad;
    }

    public List<Libro> getLibros() {
        return libros;
    }
}