package mx.asignacion.cine;

public class Boleto {
    private String nombreCliente;
    private Pelicula pelicula;
    private int fila;
    private int columna;
    private double precio;

    public Boleto(String nombreCliente, Pelicula pelicula, int fila, int columna) {
        this.nombreCliente = nombreCliente;
        this.pelicula = pelicula;
        this.fila = fila;
        this.columna = columna;
        this.precio = pelicula.getPrecio();
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "Cliente: " + nombreCliente + ", Pelicula: " + pelicula.getNombre() + ", Asiento: " + (fila+1) + "-" + (columna+1) + ", Precio: $" + precio;
    }
}
