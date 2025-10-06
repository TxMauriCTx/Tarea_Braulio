package Tareas;

public class Tarea2 {
String Cliente;
String Prducto;
int Precio;


public void Compra(){
    System.out.println("NOMBRE DEL CLIENTE " + Cliente + " QUE PRODUCTO VA COMPRAR " + Prducto + " EL SU PRECIO SERIA : " + Precio + "$");
}

    public Tarea2(String cliente, String prducto, int precio) {
        Cliente = cliente;
        Prducto = prducto;
        Precio = precio;
    }
}
