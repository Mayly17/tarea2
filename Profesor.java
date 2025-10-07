package tarea;

public class Profesor {
    String nombre;
    int edad;
    String materia;

    // Constructor
    public Profesor(String nombre, int edad, String materia) {
        this.nombre = nombre;
        this.edad = edad;
        this.materia = materia;
    }

    public void mostrarInfo() {
        System.out.println("Profesor: " + nombre + ", Edad: " + edad + ", Materia: " + materia);
    }

    public void enseñar() {
        System.out.println(nombre + " está enseñando " + materia + ".");
    }

    public void cumplirAnios() {
        edad++;
        System.out.println(nombre + " ahora tiene " + edad + " años.");
    }
}
