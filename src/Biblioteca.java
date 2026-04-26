import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private String nombre;
    private String director;
    private List<Catalogo> catalogos;
    private List<Libro> librosDisponibles;

    public Biblioteca(String nombre, String director) {
        this.nombre = nombre;
        this.director = director;
        this.catalogos = new ArrayList<>();
        this.librosDisponibles = new ArrayList<>();
        cargarLibrosIniciales();
    }

    public void crearCatalogo(int capacidad) {
        Catalogo nuevoCatalogo = new Catalogo(capacidad);
        catalogos.add(nuevoCatalogo);
    }

    // Devuelve el último catálogo creado
    public Catalogo getCatalogo() {
        if (catalogos.isEmpty()) {
            return null;
        }

        return catalogos.get(catalogos.size() - 1);
    }

    public List<Catalogo> getCatalogos() {
        return catalogos;
    }

    public void mostrarCatalogos() {

        if (catalogos.isEmpty()) {
            System.out.println("No hay catálogos creados.");
            return;
        }

        for (int i = 0; i < catalogos.size(); i++) {
            System.out.println("\n===== CATÁLOGO " + (i + 1) + " =====");
            System.out.println("Capacidad: " + catalogos.get(i).getCapacidad());
            System.out.println("Libros guardados: " + catalogos.get(i).consultarNumeroLibros());
            catalogos.get(i).mostrarLibros();
        }
    }

    public void agregarLibroBiblioteca(Libro libro) {

        if (existeLibroEnBiblioteca(libro.getIsbn())) {
            System.out.println("El libro ya existe en la biblioteca.");
            return;
        }

        librosDisponibles.add(libro);
        System.out.println("Libro agregado a la biblioteca correctamente.");
    }

    public void mostrarLibrosDisponibles() {

        if (librosDisponibles.isEmpty()) {
            System.out.println("No hay libros disponibles en la biblioteca.");
            return;
        }

        for (Libro libro : librosDisponibles) {
            System.out.println(libro.mostrarInfo());
        }
    }

    public Libro buscarLibroDisponiblePorISBN(String isbn) throws ExcepcionLibroNoEncontrado {

        for (Libro libro : librosDisponibles) {
            if (libro.getIsbn().equalsIgnoreCase(isbn)) {
                return libro;
            }
        }

        throw new ExcepcionLibroNoEncontrado("No existe ningún libro con ese ISBN en la biblioteca.");
    }

    private boolean existeLibroEnBiblioteca(String isbn) {

        for (Libro libro : librosDisponibles) {
            if (libro.getIsbn().equalsIgnoreCase(isbn)) {
                return true;
            }
        }

        return false;
    }

    private void cargarLibrosIniciales() {

        librosDisponibles.add(new LibroTerror("Stephen King", 320, "ISBN001", 8.5));
        librosDisponibles.add(new LibroTerror("Clive Barker", 280, "ISBN002", 7.8));
        librosDisponibles.add(new LibroTerror("H.P. Lovecraft", 200, "ISBN003", 9.2));
        librosDisponibles.add(new LibroTerror("Shirley Jackson", 250, "ISBN004", 8.1));
        librosDisponibles.add(new LibroTerror("Bram Stoker", 300, "ISBN005", 9.0));

        librosDisponibles.add(new LibroComedia("Terry Pratchett", 250, "ISBN006", "sarcástico"));
        librosDisponibles.add(new LibroComedia("Douglas Adams", 220, "ISBN007", "absurdo"));
        librosDisponibles.add(new LibroComedia("Woody Allen", 180, "ISBN008", "neurótico"));
        librosDisponibles.add(new LibroComedia("David Sedaris", 210, "ISBN009", "irónico"));
        librosDisponibles.add(new LibroComedia("Mark Twain", 270, "ISBN010", "clásico"));

        librosDisponibles.add(new LibroPoliciaca("Agatha Christie", 280, "ISBN011", "misterio", "Poirot"));
        librosDisponibles.add(new LibroPoliciaca("Arthur Conan Doyle", 300, "ISBN012", "intriga", "Sherlock Holmes"));
        librosDisponibles.add(new LibroPoliciaca("Raymond Chandler", 260, "ISBN013", "intriga", "Philip Marlowe"));
        librosDisponibles.add(new LibroPoliciaca("Dashiell Hammett", 240, "ISBN014", "misterio", "Sam Spade"));
        librosDisponibles.add(new LibroPoliciaca("Patricia Highsmith", 230, "ISBN015", "intriga", "Ripley"));

        librosDisponibles.add(new LibroTerror("Dean Koontz", 310, "ISBN016", 7.5));
        librosDisponibles.add(new LibroComedia("Jon Stewart", 190, "ISBN017", "satírico"));
        librosDisponibles.add(new LibroPoliciaca("Gillian Flynn", 270, "ISBN018", "misterio", "Nick"));
        librosDisponibles.add(new LibroTerror("Anne Rice", 340, "ISBN019", 8.3));
        librosDisponibles.add(new LibroComedia("Bill Bryson", 260, "ISBN020", "humor viajero"));
    }
}