package Tareas;

public class Tarea {
     String Nombre;
     String Modelo;
     String Marca;
     int Año;


    public void Presentacion(){
        System.out.println("LES PRESENTO LAS MARCAS DE LOS AUTOS "+ Nombre + " MODELO DE AUTO" + Modelo + " MARCA DEL AUTO " + Marca + " AÑO DEL AUTO " + Año);
    }


     public Tarea(String nombre, String modelo, String marca, int año) {
        Nombre = nombre;
        Modelo = modelo;
        Marca = marca;
        Año = año;
    }





    }


