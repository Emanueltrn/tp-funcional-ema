package com.tpfuncional.libro;
import java.util.*; import java.util.stream.*;
public class LibroService {
    public static void ejecutar(){
        List<Libro> libros=List.of(
            new Libro("Java","Deitel",900,300),
            new Libro("POO","Smith",250,150),
            new Libro("Algoritmos","Knuth",500,600)
        );
        libros.stream().filter(l->l.getPaginas()>300).map(Libro::getTitulo)
            .sorted().forEach(System.out::println);
        System.out.println("\nPromedio paginas:");
        System.out.println(libros.stream().collect(Collectors.averagingInt(Libro::getPaginas)));
        System.out.println("\nLibros por autor:");
        System.out.println(libros.stream().collect(Collectors.groupingBy(Libro::getAutor,Collectors.counting())));
        System.out.println("\nLibro mss caro:");
        libros.stream().max(Comparator.comparingDouble(Libro::getPrecio)).ifPresent(System.out::println);
    }
}
