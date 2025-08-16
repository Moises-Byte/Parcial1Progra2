
public class RegistroEstudiantes {
    private String codigo;
    private String nombre;
    private String apellido;
    private String fechaNacimiento;
    private String correoElectronico;
    private String telefono;

    public RegistroEstudiantes(String codigo, String nombre, String apellido,
                               String fechaNacimiento, String correoElectronico, String telefono) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.correoElectronico = correoElectronico;
        this.telefono = telefono;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public String getCorreoElectronico() { return correoElectronico; }
    public String getTelefono() { return telefono; }

    public void mostrarEstudiante() {
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Fecha de nacimiento: " + fechaNacimiento);
        System.out.println("Correo: " + correoElectronico);
        System.out.println("Teléfono: " + telefono);
    }
}

