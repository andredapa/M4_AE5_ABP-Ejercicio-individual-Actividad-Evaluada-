package clases;


import java.util.ArrayList;

public class Prestamo {
   
    private String nombre;
    private ArrayList<Libro> libros;
    private boolean estatus;

    // Constructor sin argumentos
    public Prestamo() {
        this.nombre = "Invitado";
        this.libros = new ArrayList<>();
        this.estatus = true;
    }

    // Constructor sobrecargado
    public Prestamo(String nombre, boolean estatus) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
        this.estatus = estatus;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Libro> getLibros() {
        return libros;
    }

    public void setLibros(ArrayList<Libro> libros) {
        this.libros = libros;
    }

    public boolean isEstatus() {
        return estatus;
    }

    public void setEstatus(boolean estatus) {
        this.estatus = estatus;
    }

    // Métodos
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public String mostrarEstatus() {
        if (estatus) {
            return "El préstamo está activo.";
        } else {
            return "El préstamo está inactivo.";
        }
    }


    public void mostrarDetallesDelPrestamo() {
        System.out.println(" Usuario: " + nombre);
        System.out.println(" Libros en préstamo:");
        for (Libro libro : libros) {
            System.out.println("   - " + libro.toString());
        }
        System.out.println(" Total de reemplazo: $" + calcularTotalDeReemplazo());
        System.out.println(mostrarEstatus());
        System.out.println("--------------------------------------------------");
    }

    public double calcularTotalDeReemplazo() {
        double total = 0;
        for (Libro libro : libros) {
            total += libro.getPrecioDeReemplazo();
        }
        return total;
    }
}
