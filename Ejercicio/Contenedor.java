public class Contenedor {

    private static int contador = 0;

    private int id;
    private double peso;
    private String origen;

    public Contenedor(double peso, String origen) {
        this.id = contador++;
        this.peso = peso;
        this.origen = origen;
    }

    public int getId() {
        return id;
    }

    public double getPeso() {
        return peso;
    }

    public String getOrigen() {
        return origen;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Peso: " + peso + " | Origen: " + origen;
    }
}