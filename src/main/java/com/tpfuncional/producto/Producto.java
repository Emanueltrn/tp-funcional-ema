package com.tpfuncional.producto;
public class Producto {
    private String nombre,categoria; private double precio; private int stock;
    public Producto(String n,String c,double p,int s){nombre=n;categoria=c;precio=p;stock=s;}
    public String getNombre(){return nombre;} public String getCategoria(){return categoria;}
    public double getPrecio(){return precio;} public int getStock(){return stock;}
    public String toString(){return nombre+" $"+precio+" ("+categoria+")";}
}
