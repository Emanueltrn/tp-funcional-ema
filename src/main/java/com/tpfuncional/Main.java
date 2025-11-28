package com.tpfuncional;
import com.tpfuncional.alumno.AlumnoService;
import com.tpfuncional.producto.ProductoService;
import com.tpfuncional.libro.LibroService;
import com.tpfuncional.empleado.EmpleadoService;

public class Main {
    public static void main(String[] args) {
        System.out.println("caso 1 - alumnos");
        AlumnoService.ejecutar();
        System.out.println("\ncaso 2 - productos");
        ProductoService.ejecutar();
        System.out.println("\ncaso 3 - libros");
        LibroService.ejecutar();
        System.out.println("\ncaso 4 - empleados");
        EmpleadoService.ejecutar();
    }
}
