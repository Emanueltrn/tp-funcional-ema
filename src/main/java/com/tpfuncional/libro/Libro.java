package com.tpfuncional.libro;
public class Libro {
    private String titulo,autor; private int paginas; private double precio;
    public Libro(String t,String a,int p,double pr){titulo=t;autor=a;paginas=p;precio=pr;}
    public String getTitulo(){return titulo;} public String getAutor(){return autor;}
    public int getPaginas(){return paginas;} public double getPrecio(){return precio;}
    public String toString(){return titulo+" - $"+precio;}
}
