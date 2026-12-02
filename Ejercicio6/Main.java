public class Main {
    public static void main(String[] args) {
        
        Estudiantes estudiantes = new Estudiantes(null, null);

        estudiantes.AgregarEstu("Andres", Jornadas.MAÑANA);
        estudiantes.AgregarEstu("Kvarastkhelia", Jornadas.TARDE);
        estudiantes.AgregarEstu("Dybala", Jornadas.TARDE);
        estudiantes.AgregarEstu("Andresito", Jornadas.TARDE);
        estudiantes.AgregarEstu("Carlos", Jornadas.NOCHE);
        estudiantes.AgregarEstu("Michael", Jornadas.NOCHE);
        estudiantes.AgregarEstu("Kendrick", Jornadas.TARDE);
        estudiantes.AgregarEstu("Mojoncio", Jornadas.TARDE);
        estudiantes.AgregarEstu("Patricio", Jornadas.NOCHE);


        estudiantes.Mostrar();
    }
}
