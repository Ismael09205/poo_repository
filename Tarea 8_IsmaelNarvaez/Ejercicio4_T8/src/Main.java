public class Main {
    public static void main(String[] args) {
        Biblioteca bib = new Biblioteca("MiBiblioteca");

        // crear material invalido (titulo vacio)
        try {
            new Libro(Biblioteca.generarCodigoAleatorio("LIB"), "", "AutorX", 2020, 100, "EditorialX", false);
        } catch (IllegalArgumentException e) {
            System.out.println("Error creacion: " + e.getMessage());
        }

        // crear material invalido (anio < 1000)
        try {
            new Revista(Biblioteca.generarCodigoAleatorio("REV"), "Rev1", "AutorY", 900, 1, "Enero", false);
        } catch (IllegalArgumentException e) {
            System.out.println("Error creacion: " + e.getMessage());
        }

        // Agregar 8 materiales validos
        try {
            Libro l1 = new Libro("LIB-101", "Java Basico", "AutorA", 2018, 200, "Ed1", false);
            Libro l2 = new Libro("LIB-102", "Java Avanzado", "AutorB", 2020, 300, "Ed2", true);
            Revista r1 = new Revista("REV-103", "Ciencia Hoy", "Editor1", 2019, 12, "Marzo", false);
            Revista r2 = new Revista("REV-104", "Tecnologia", "Editor2", 2021, 5, "Abril", true);
            DVD d1 = new DVD("DVD-105", "Pelicula A", "Director1", 2015, 120, "Accion", true);
            DVD d2 = new DVD("DVD-106", "Pelicula B", "Director2", 2017, 90, "Drama", false);
            Libro o1 = new Libro("LIB-107", "Aprender SQL", "AutorC", 2016, 150, "Ed3", false);
            Revista o2 = new Revista("REV-108", "Moda", "Editor3", 2014, 8, "Mayo", false);

            bib.agregarMaterial(l1);
            bib.agregarMaterial(l2);
            bib.agregarMaterial(r1);
            bib.agregarMaterial(r2);
            bib.agregarMaterial(d1);
            bib.agregarMaterial(d2);
            bib.agregarMaterial(o1);
            bib.agregarMaterial(o2);
        } catch (CodigoInvalidoException e) {
            System.out.println("Codigo invalido al agregar: " + e.getMessage());
        }

        // realizar 4 prestamos exitosos
        try {
            bib.prestarMaterial("LIB-101");
            bib.prestarMaterial("REV-103");
            bib.prestarMaterial("DVD-105");
            bib.prestarMaterial("LIB-102");
            System.out.println("Prestamos realizados");
        } catch (RuntimeException e) {
            System.out.println("Error prestamo: " + e.getMessage());
        }

        // probar prestamo ya prestado
        try {
            bib.prestarMaterial("LIB-101");
        } catch (MaterialNoDisponibleException e) {
            System.out.println("No disponible: " + e.getMessage());
        }

        // buscar material inexistente
        try {
            bib.buscarMaterial("LIB-999");
        } catch (MaterialNoEncontradoException e) {
            System.out.println("Buscar: " + e.getMessage());
        }

        // devolver 2 materiales con retraso y mostrar multas
        try {
            double multa1 = bib.devolverMaterial("LIB-101", 3);
            double multa2 = bib.devolverMaterial("DVD-105", 5);
            System.out.println("Multa LIB-101: " + multa1);
            System.out.println("Multa DVD-105: " + multa2);
        } catch (Exception e) {
            System.out.println("Error devolucion: " + e.getMessage());
        }

        // listar disponibles
        System.out.println("Materiales disponibles:");
        bib.listarMaterialesDisponibles();

        // ordenar por anio y mostrar
        bib.ordenarPorAnio();
        System.out.println("Catalogo ordenado por anio:");
        System.out.println(bib);
    }
}
