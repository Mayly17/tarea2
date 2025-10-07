package tarea;

public class Curso {
    String nombre;
    String instructor;
    int duracion;  // en horas
    int numeroEstudiantes;

    // Constructor
    public Curso(String nombre, String instructor, int duracion, int numeroEstudiantes) {
        this.nombre = nombre;
        this.instructor = instructor;
        this.duracion = duracion;
        this.numeroEstudiantes = numeroEstudiantes;
    }

    public void mostrarInfo() {
        System.out.println("Curso: " + nombre + ", Instructor: " + instructor + ", Duración: " + duracion + " horas, Estudiantes inscritos: " + numeroEstudiantes);
    }

    public void inscribirEstudiante() {
        numeroEstudiantes++;
        System.out.println("Se ha inscrito un nuevo estudiante. Total: " + numeroEstudiantes);
    }

    public void finalizarCurso() {
        System.out.println("El curso " + nombre + " ha finalizado.");
    }
}
