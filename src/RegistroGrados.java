
public class RegistroGrados {
    private String codigoGrado;
    private String descripcionGrado;

    public RegistroGrados(String codigoGrado, String descripcionGrado) {
        this.codigoGrado = codigoGrado;
        this.descripcionGrado = descripcionGrado;
    }

    public String getCodigoGrado() { return codigoGrado; }
    public String getDescripcionGrado() { return descripcionGrado; }

    public void mostrarGrado() {
        System.out.println("Código de grado: " + codigoGrado);
        System.out.println("Descripción de grado: " + descripcionGrado);
    }
}

