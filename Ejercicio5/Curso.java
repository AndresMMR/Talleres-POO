import java.util.ArrayList;
public class Curso {
    String nombre;
    ArrayList<String> estudiante = new ArrayList<>();
    
    public void agregarEstu(String nombre){
        estudiante.add(nombre);
    }

    public void mostrarEstu() {
        for (String nombre : estudiante) {
            System.out.println(nombre);
        }
    }
}

