package Tareas;

public class Tarea1 {
    String Nombre;
    String Curso;
    String Grado;
    int edad;


    public void Saludar(){
        System.out.println("HOLA ME LLAMO " + Nombre + " MI CUROS FAVORITO ES " + Curso + " EL GRADO QUE ESTOY ES " + Grado + " GRADO Y LA EDAD QUE TENGO ES: " + edad);
    }



    public Tarea1(String nombre, String curso, String grado, int edad) {
        Nombre = nombre;
        Curso = curso;
        Grado = grado;
        this.edad = edad;
    }
}
