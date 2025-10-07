package tarea;

public class CarroMain {
    public static void main(String[] args) {
        Carro miCarro1 = new Carro("Toyota", "Corolla", "Rojo");
        Carro miCarro2 = new Carro("Toyota", "Corolla", "Negro");
        Carro miCarro3 = new Carro("Toyota", "Corolla", "Gris");
        Carro miCarro4 = new Carro("Toyota", "Corolla", "Azul");

        miCarro1.mostrarInfo();
        miCarro1.acelerar();
        miCarro1.frenar();
        System.out.println("*****************************");
        miCarro4.mostrarInfo();
        miCarro4.acelerar();
        miCarro4.frenar();
    }
}
