package Tareas;

public class Tarea2Main {
    public static void main(String[] args) {
        Tarea2 Cliente1 = new Tarea2("CARLOS","LECHE",5);
        Tarea2 Cliente2 = new Tarea2("MATEO","PANETON",16);
        Tarea2 Cliente3 = new Tarea2("MARIA","HUEVO",3);

        Cliente1.Compra();
        System.out.println("=============================================================================");
        Cliente2.Compra();
        System.out.println("=============================================================================");
        Cliente3.Compra();





    }
}
