package com.tpfuncional.empleado;
import java.util.*; import java.util.stream.*;
public class EmpleadoService {
    public static void ejecutar(){
        List<Empleado> empleados=List.of(
            new Empleado("Ana","IT",3000,22),
            new Empleado("Luis","HR",1800,30),
            new Empleado("Pedro","IT",4000,25),
            new Empleado("Maria","Ventas",2500,20)
        );
        empleados.stream().filter(e->e.getSalario()>2000)
            .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
            .forEach(System.out::println);
        System.out.println("\nPromedio salario:");
        System.out.println(empleados.stream().collect(Collectors.averagingDouble(Empleado::getSalario)));
        System.out.println("\nSalarios por depto:");
        System.out.println(empleados.stream().collect(Collectors.groupingBy(
            Empleado::getDepartamento,Collectors.summingDouble(Empleado::getSalario))));
        System.out.println("\n2 mas jovenes:");
        empleados.stream().sorted(Comparator.comparingInt(Empleado::getEdad))
            .limit(2).forEach(System.out::println);
    }
}
