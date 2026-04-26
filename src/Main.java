import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central", "Lucas");

        int opcion = -1;

        do {
            System.out.println("\n===== MENÚ BIBLIOTECA =====");
            System.out.println("1. Construir nuevo catálogo");
            System.out.println("2. Agregar libro a la biblioteca");
            System.out.println("3. Mostrar libros disponibles en la biblioteca");
            System.out.println("4. Agregar libro al último catálogo por ISBN");
            System.out.println("5. Buscar libro en el último catálogo por ISBN");
            System.out.println("6. Consultar número de libros del último catálogo");
            System.out.println("7. Mostrar todos los libros del último catálogo");
            System.out.println("8. Sacar libro del último catálogo");
            System.out.println("9. Exportar último catálogo a libros.obj");
            System.out.println("10. Mostrar todos los catálogos");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {

                    case 1:
                        System.out.print("Introduce la capacidad del catálogo: ");
                        int capacidad = Integer.parseInt(sc.nextLine());

                        biblioteca.crearCatalogo(capacidad);
                        System.out.println("Catálogo creado correctamente con capacidad para " + capacidad + " libros.");
                        break;

                    case 2:
                        agregarLibroABiblioteca(sc, biblioteca);
                        break;

                    case 3:
                        biblioteca.mostrarLibrosDisponibles();
                        break;

                    case 4:
                        comprobarCatalogo(biblioteca);

                        System.out.print("Introduce el ISBN del libro disponible: ");
                        String isbnAgregar = sc.nextLine();

                        Libro libro = biblioteca.buscarLibroDisponiblePorISBN(isbnAgregar);
                        biblioteca.getCatalogo().agregarLibro(libro);

                        System.out.println("Libro agregado al catálogo correctamente.");
                        break;

                    case 5:
                        comprobarCatalogo(biblioteca);

                        System.out.print("Introduce el ISBN a buscar en el catálogo: ");
                        String isbnBuscar = sc.nextLine();

                        Libro libroEncontrado = biblioteca.getCatalogo().buscarPorISBN(isbnBuscar);
                        System.out.println(libroEncontrado.mostrarInfo());
                        break;

                    case 6:
                        comprobarCatalogo(biblioteca);

                        System.out.println("Número de libros en el catálogo: " +
                                biblioteca.getCatalogo().consultarNumeroLibros());
                        break;

                    case 7:
                        comprobarCatalogo(biblioteca);

                        biblioteca.getCatalogo().mostrarLibros();
                        break;

                    case 8:
                        comprobarCatalogo(biblioteca);

                        System.out.print("Introduce el ISBN del libro a sacar del catálogo: ");
                        String isbnEliminar = sc.nextLine();

                        biblioteca.getCatalogo().eliminarLibro(isbnEliminar);
                        System.out.println("Libro eliminado del catálogo correctamente.");
                        break;

                    case 9:
                        comprobarCatalogo(biblioteca);

                        exportarCatalogo(biblioteca);
                        break;

                    case 10:
                        biblioteca.mostrarCatalogos();
                        break;

                    case 0:
                        System.out.println("Saliendo del programa...");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: debes introducir un número válido.");

            } catch (ExcepcionCatalogoLleno | ExcepcionLibroNoEncontrado e) {
                System.out.println("Error: " + e.getMessage());

            } catch (NullPointerException e) {
                System.out.println("Error: primero debes construir un catálogo.");
            }

        } while (opcion != 0);

        sc.close();
    }

    private static void agregarLibroABiblioteca(Scanner sc, Biblioteca biblioteca) {

        System.out.println("\nTipo de libro:");
        System.out.println("1. Terror");
        System.out.println("2. Comedia");
        System.out.println("3. Policiaca");
        System.out.print("Elige tipo: ");

        int tipo = Integer.parseInt(sc.nextLine());

        System.out.print("Autor: ");
        String autor = sc.nextLine();

        System.out.print("Número de páginas: ");
        int paginas = Integer.parseInt(sc.nextLine());

        System.out.print("ISBN: ");
        String isbn = sc.nextLine();

        Libro libro;

        switch (tipo) {
            case 1:
                System.out.print("Calificación: ");
                double calificacion = Double.parseDouble(sc.nextLine());
                libro = new LibroTerror(autor, paginas, isbn, calificacion);
                break;

            case 2:
                System.out.print("Tipo de humor: ");
                String tipoHumor = sc.nextLine();
                libro = new LibroComedia(autor, paginas, isbn, tipoHumor);
                break;

            case 3:
                System.out.print("Trama misterio/intriga: ");
                String trama = sc.nextLine();

                System.out.print("Personaje: ");
                String personaje = sc.nextLine();

                libro = new LibroPoliciaca(autor, paginas, isbn, trama, personaje);
                break;

            default:
                System.out.println("Tipo no válido.");
                return;
        }

        biblioteca.agregarLibroBiblioteca(libro);
    }

    private static void comprobarCatalogo(Biblioteca biblioteca) {
        if (biblioteca.getCatalogo() == null) {
            throw new NullPointerException();
        }
    }

    private static void exportarCatalogo(Biblioteca biblioteca) {

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("libros.obj"))) {

            oos.writeObject(biblioteca.getCatalogo().getLibros());
            System.out.println("Catálogo exportado correctamente a libros.obj.");

        } catch (Exception e) {
            System.out.println("Error al exportar el catálogo.");
        }
    }
}