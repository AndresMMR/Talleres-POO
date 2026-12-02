import java.util.ArrayList;
public class Estudiantes {

    String nombre;
    Jornadas jornada;
    
    
    public Estudiantes (String nombre, Jornadas jornada){
        this.nombre = nombre;
        this.jornada = jornada;    
    }
    
    ArrayList<Estudiantes> estudiantes = new ArrayList<>();
    
    public void AgregarEstu (String nombre, Jornadas jornada) {
        estudiantes.add(new Estudiantes(nombre, jornada));   
    }

    public void Mostrar(){
        for (Estudiantes e  : estudiantes) {
            if (e.jornada == Jornadas.TARDE) {
                System.out.println("Estudiante: " + e.nombre + " - Jornada " + (e.jornada));
            }
        }
    }
}