package src;

import clases.Libro;
import clases.Prestamo;

public class Aplicacion {
    public static void main(String[] args) {
        
        // 2 préstamos sin usuario especificado
        Prestamo p1 = new Prestamo();
        Prestamo p2 = new Prestamo();

        // 3 préstamos personalizados
        Prestamo p3 = new Prestamo("Andrea", true);
        Prestamo p4 = new Prestamo("Carlos", false);
        Prestamo p5 = new Prestamo("Lucía", true);

        // Agregar libros a cada préstamo
        p1.agregarLibro(new Libro("El Quijote", "Miguel de Cervantes", 20000));
        p1.agregarLibro(new Libro("Cien años de soledad", "Gabriel García Márquez", 25000));

        p2.agregarLibro(new Libro("El Principito", "Antoine de Saint-Exupéry", 15000));
        p2.agregarLibro(new Libro("1984", "George Orwell", 18000));

        p3.agregarLibro(new Libro("Don Juan Tenorio", "José Zorrilla", 12000));
        p3.agregarLibro(new Libro("La Odisea", "Homero", 22000));

        p4.agregarLibro(new Libro("Hamlet", "William Shakespeare", 17000));
        p4.agregarLibro(new Libro("Crimen y castigo", "Fiódor Dostoyevski", 28000));

        p5.agregarLibro(new Libro("La Metamorfosis", "Franz Kafka", 16000));
        p5.agregarLibro(new Libro("Rayuela", "Julio Cortázar", 21000));

        // Mostrar detalles de cada préstamo
        p1.mostrarDetallesDelPrestamo();
        p2.mostrarDetallesDelPrestamo();
        p3.mostrarDetallesDelPrestamo();
        p4.mostrarDetallesDelPrestamo();
        p5.mostrarDetallesDelPrestamo();
    }
}

