
public class Main {
    public static void main(String[] args) {

        RegistroEstudiantes estudiante = new RegistroEstudiantes(
                "09092417747", "Daryl", "Campos", "13/11/2006", "darylmoises81@gmail.com", "58323279"
        );


        RegistroGrados grado = new RegistroGrados("G01", "IngenieriaenSistemas ");


        RegistroSecciones seccion = new RegistroSecciones("S2", "Sección A");


        RegistroInscripciones inscripcion = new RegistroInscripciones(estudiante, grado, seccion);


        inscripcion.mostrarInscripcion();
    }
}
