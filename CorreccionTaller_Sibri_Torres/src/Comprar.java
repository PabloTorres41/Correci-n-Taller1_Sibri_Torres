public class Comprar {
    private String cliente;
    private String pelicula;
    private int entradas;
    private int capacidad;

    public Comprar(String cliente, String pelicula, int entradas, int capacidad) {
        this.cliente = cliente;
        this.pelicula = pelicula;
        this.entradas = entradas;
        this.capacidad = capacidad;
    }

    public String getCliente() {
        return cliente;
    }

    public String getPelicula() {
        return pelicula;
    }

    public int getEntradas() {
        return entradas;
    }

    public int getCapacidad() {
        return capacidad;
    }

    @Override
    public String toString() {
        return "Cliente: " + cliente +
                ", Película: " + pelicula +
                ", Entradas: " + entradas +
                ", Capacidad: " + capacidad + "\n";
    }
}