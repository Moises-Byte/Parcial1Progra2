public class RegistroInscripciones {
    private RegistroEstudiantes estudiante;
    private RegistroGrados grado;
    private RegistroSecciones seccion;

    public RegistroInscripciones(RegistroEstudiantes estudiante, RegistroGrados grado, RegistroSecciones seccion) {
        this.estudiante = estudiante;
        this.grado = grado;
        this.seccion = seccion;
    }

    public void mostrarInscripcion() {
        System.out.println("===== DATOS DE INSCRIPCIÓN =====");
        estudiante.mostrarEstudiante();
        grado.mostrarGrado();
        seccion.mostrarSeccion();
        System.out.println("===============================");
    }
}

