public class Buque {

    private String nombre;

    public Buque(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Buque: " + nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}