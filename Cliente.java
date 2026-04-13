package BancoNuevo;
//LocalDate añadido desde github
import java.time.LocalDate;

public class Cliente {
    private String dni;
    private String nombre;
    private String apellido;
    private String direccion;
    private LocalDate fechaNacimiento;
    private String localidad;


    public Cliente(String dni, String nombre, String apellido, String direccion, LocalDate fechaNacimiento,
            String localidad) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
        this.localidad = localidad;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String nombreCompleto() {
        return this.nombre + " " + this.apellido;
    }

    public String direccionCompleta(){
        return this.direccion + " " + this.localidad;
    }

    @Override
    public String toString() {
        return "Cliente [dni=" + dni + ", nombre=" + nombre + ", apellido=" + apellido + ", direccion=" + direccion
                + ", fechaNacimiento=" + fechaNacimiento + ", localidad=" + localidad + "]";
    }

    
}
