package EJ1;

public class Persona {
    private String nombre;
    private int edad;

    public Persona() {
    }

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void mostrarInfo() {
        System.out.println("Persona{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                '}');
    }

    private String Saludar() {
        return "Hola";
    }
}
