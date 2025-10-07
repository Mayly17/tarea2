package tarea;

public class Carro {
    String marca;
    String modelo;
    String color;

    // Constructor
    public Carro(String marca, String modelo, String color) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
    }

    public void mostrarInfo() {
        System.out.println("Carro: " + marca + " " + modelo + ", Color: " + color);
    }

    public void acelerar() {
        System.out.println(marca + " " + modelo + " está acelerando.");
    }

    public void frenar() {
        System.out.println(marca + " " + modelo + " está frenando.");
    }
}


