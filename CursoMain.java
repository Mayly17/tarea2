package tarea;

public class CursoMain {
    public static void main(String[] args) {
        Curso curso1 = new Curso("Programación Java", "Ana López", 40, 25);
        Curso curso2 = new Curso("ofimatica", "Daniel", 40, 25);
        Curso curso3 = new Curso("Bases de Datos","julio torres", 30, 20);
        Curso curso4 = new Curso("Desarrollo Web","leon rivera", 50, 30);

        curso1.mostrarInfo();
        curso1.inscribirEstudiante();
        curso1.finalizarCurso();
        System.out.println("*****************************");
        curso3.mostrarInfo();
        curso3.inscribirEstudiante();
        curso3.finalizarCurso();

    }
}
