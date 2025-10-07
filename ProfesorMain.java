package tarea;

public class ProfesorMain {
    public static void main(String[] args) {
        Profesor profe1 = new Profesor("Juan Pérez", 40, "Matemáticas");
        Profesor profe2 = new Profesor("Ramos Luis", 29, "Matemáticas");
        Profesor profe3 = new Profesor("Juana Garcia", 45, "Matemáticas");
        Profesor profe4 = new Profesor("Maria Isabel", 24, "Matemáticas");

        profe1.mostrarInfo();
        profe1.enseñar();
        profe1.cumplirAnios();
        System.out.println("*****************************");
        profe2.mostrarInfo();
        profe2.enseñar();
    }
}
