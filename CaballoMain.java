package tarea;

public class CaballoMain {
    public static void main(String[] args) {
        Caballo caballo1 = new Caballo("Spirit", 7, "Marrón");
        Caballo caballo2 = new Caballo("Rayo", 10, "Negro");
        Caballo caballo3 = new Caballo("Relámpago", 5, "Blanco");

        caballo1.mostrarInfo();
        caballo1.galopar();
        caballo1.cumplirAnios();
        System.out.println("****************");
        caballo2.mostrarInfo();
        caballo3.galopar();
    }
}
