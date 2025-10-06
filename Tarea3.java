package Tareas;

public class Tarea3 {
    String NombreClub;
    String Estadio;
    String Fecha;

    public void Partido(){
        System.out.println("EL CLUB QUE JUGARA ES " + NombreClub + " ESTADIO QUE VA JUAGAR" + Estadio + " LA FECHA QUE JUGARA ES: " + Fecha);
    }


    public Tarea3(String nombreClub, String estadio, String fecha) {
        NombreClub = nombreClub;
        Estadio = estadio;
        Fecha = fecha;
    }
}

