import java.util.ArrayList;

public class Estudiantes {

    public static void main(String[] args) {
        
        ArrayList<String> estudiantes = new ArrayList<>();

        estudiantes.add("Andres");
        estudiantes.add("Aubameyang");
        estudiantes.add("Hamsik");
        estudiantes.add("Michael");

        for (String estudiante : estudiantes) {
            System.out.println(estudiante);
        }

        estudiantes.remove(1);

        System.out.println();

        for (String estudiante : estudiantes) {
            System.out.println(estudiante);
        }
    }
}