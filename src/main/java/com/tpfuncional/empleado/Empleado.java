package com.tpfuncional.empleado;
public class Empleado {
    private String nombre,departamento; private double salario; private int edad;
    public Empleado(String n,String d,double s,int e){nombre=n;departamento=d;salario=s;edad=e;}
    public String getNombre(){return nombre;} public String getDepartamento(){return departamento;}
    public double getSalario(){return salario;} public int getEdad(){return edad;}
    public String toString(){return nombre+" - $"+salario;}
}
