
public class RegistroSecciones {
    private String codigoSeccion;
    private String descripcionSeccion;

    public RegistroSecciones(String codigoSeccion, String descripcionSeccion) {
        this.codigoSeccion = codigoSeccion;
        this.descripcionSeccion = descripcionSeccion;
    }

    public String getCodigoSeccion() { return codigoSeccion; }
    public String getDescripcionSeccion() { return descripcionSeccion; }

    public void mostrarSeccion() {
        System.out.println("Código de sección: " + codigoSeccion);
        System.out.println("Descripción de sección: " + descripcionSeccion);
    }
}

