package Tareas;

public class Tarea3Main {
    public static void main(String[] args) {
        Tarea3 Estadio1 = new Tarea3("REAL MADRID","BERNABEO","15/05/2025");
        Tarea3 Estadio2 = new Tarea3("BARCELONA","CAM NOUP","20/04/2025");
        Tarea3 Estadio3 = new Tarea3("CHELSEA","CARTUJA","30/10/2025");

        Estadio1.Partido();
        System.out.println("========================================================================================");
        Estadio2.Partido();
        System.out.println("========================================================================================");
        Estadio3.Partido();


    }
}
