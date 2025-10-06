package Tareas;

public class Tarea4 {
    String Nombre;
    String Banco;
    int Monto;

    public void Banco(){
        System.out.println("NOMBRE DEL CLIENTE: " + Nombre + " EL PRESTAMO EN QUE BANCO VAS SACAR  " + Banco + " QUE CANTIDAD DE MONTO VAS SACAR: " + Monto + "$" );
    }


    public Tarea4(String nombre, String banco, int monto) {
        Nombre = nombre;
        Banco = banco;
        Monto = monto;
    }
}


