package com.tpfuncional.alumno;
import java.util.*; import java.util.stream.*;
public class AlumnoService {
    public static void ejecutar(){
        List<Alumno> alumnos=List.of(
            new Alumno("Ana",8,"1A"), new Alumno("Luis",6,"1B"),
            new Alumno("Pedro",9,"1A"), new Alumno("Maria",10,"1C")
        );
        System.out.println("1) Aprobados:");
        alumnos.stream().filter(a->a.getNota()>=7).map(a->a.getNombre().toUpperCase())
            .sorted().forEach(System.out::println);
        System.out.println("\n2) Promedio:");
        System.out.println(alumnos.stream().collect(Collectors.averagingDouble(Alumno::getNota)));
        System.out.println("\n3) Agrupados:");
        System.out.println(alumnos.stream().collect(Collectors.groupingBy(Alumno::getCurso)));
        System.out.println("\n4) Top 3:");
        alumnos.stream().sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
            .limit(3).forEach(System.out::println);
    }
}
