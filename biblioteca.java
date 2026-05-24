import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

class Libro {
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponible;

    public Libro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponible = true;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void prestar() {
        disponible = false;
    }

    public void devolver() {
        disponible = true;
    }

    public void mostrarInfo() {
        System.out.println("\n----- INFORMACIÓN DEL LIBRO -----");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("ISBN: " + isbn);
        System.out.println("Disponible: " + (disponible ? "Sí" : "No"));
    }
}

class Biblioteca {
    private ArrayList<Libro> libros;

    public Biblioteca() {
        libros = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public void consultarLibro(String isbn) {

        for (Libro libro : libros) {

            if (libro.getIsbn().equals(isbn)) {
                libro.mostrarInfo();
                return;
            }
        }

        System.out.println("Libro no encontrado.");
    }

    public void prestarLibro(String isbn) {

        for (Libro libro : libros) {

            if (libro.getIsbn().equals(isbn)) {

                if (libro.isDisponible()) {
                    libro.prestar();
                    System.out.println("Libro prestado correctamente.");
                } else {
                    System.out.println("El libro ya está prestado.");
                }

                return;
            }
        }

        System.out.println("Libro no encontrado.");
    }

    public void devolverLibro(String isbn, LocalDate fechaLimite) {

        for (Libro libro : libros) {

            if (libro.getIsbn().equals(isbn)) {

                libro.devolver();
                System.out.println("Libro devuelto correctamente.");

                LocalDate fechaActual = LocalDate.now();

                if (fechaLimite.isBefore(fechaActual)) {
                    System.out.println("MULTA: El libro fue entregado con retraso.");
                }

                return;
            }
        }

        System.out.println("Libro no encontrado.");
    }

    public void verificarInventario() {

        System.out.println("===== INVENTARIO =====");

        for (Libro libro : libros) {
            libro.mostrarInfo();
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregarLibro(
                new Libro("Cien años de soledad",
                        "Gabriel García Márquez",
                        "111"));

        biblioteca.agregarLibro(
                new Libro("El principito",
                        "Antoine de Saint-Exupéry",
                        "222"));

        biblioteca.agregarLibro(
                new Libro("Don Quijote",
                        "Miguel de Cervantes",
                        "333"));

        int opcion;

        do {

            System.out.println("===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1. Consultar libro");
            System.out.println("2. Prestar libro");
            System.out.println("3. Devolver libro");
            System.out.println("4. Verificar inventario");
            System.out.println("5. Salir");

            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Ingrese el ISBN del libro: ");
                    String isbnConsulta = sc.nextLine();

                    biblioteca.consultarLibro(isbnConsulta);

                    break;

                case 2:

                    System.out.print("Ingrese el ISBN del libro: ");
                    String isbnPrestamo = sc.nextLine();

                    biblioteca.prestarLibro(isbnPrestamo);

                    break;

                case 3:

                    System.out.print("Ingrese el ISBN del libro: ");
                    String isbnDevolucion = sc.nextLine();

                    System.out.print("Ingrese la fecha límite (AAAA-MM-DD): ");
                    String fechaTexto = sc.nextLine();

                    LocalDate fechaLimite = LocalDate.parse(fechaTexto);

                    biblioteca.devolverLibro(isbnDevolucion, fechaLimite);

                    break;

                case 4:

                    biblioteca.verificarInventario();

                    break;

                case 5:

                    System.out.println("Saliendo del sistema...");
                    break;

                default:

                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}