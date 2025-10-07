package tarea;

public class Caballo {
     String nombre;
     int edad;
     String color;

    // Constructor
    public Caballo(String nombre, int edad, String color) {
        this.nombre = nombre;
        this.edad = edad;
        this.color = color;
    }

    public void mostrarInfo() {
        System.out.println("Caballo: " + nombre + ", Edad: " + edad + ", Color: " + color);
    }

    public void galopar() {
        System.out.println(nombre + " está galopando.");
    }

    public void cumplirAnios() {
        edad++;
        System.out.println(nombre + " ahora tiene " + edad + " años.");
    }
}
