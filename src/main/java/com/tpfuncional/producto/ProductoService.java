package com.tpfuncional.producto;
import java.util.*; import java.util.stream.*;
public class ProductoService {
    public static void ejecutar(){
        List<Producto> productos=List.of(
            new Producto("Teclado","Electronica",150,10),
            new Producto("Mouse","Electronica",80,20),
            new Producto("Silla","Hogar",300,5),
            new Producto("Mesa","Hogar",500,2)
        );
        productos.stream().filter(p->p.getPrecio()>100)
            .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
            .forEach(System.out::println);
        System.out.println("\nStock por categoria:");
        System.out.println(productos.stream().collect(Collectors.groupingBy(
            Producto::getCategoria,Collectors.summingInt(Producto::getStock))));
        System.out.println("\nNombres y precios:");
        System.out.println(productos.stream().map(p->p.getNombre()+" - $"+p.getPrecio())
            .collect(Collectors.joining("; ")));
        System.out.println("\nPromedio general:");
        System.out.println(productos.stream().collect(Collectors.averagingDouble(Producto::getPrecio)));
    }
}
