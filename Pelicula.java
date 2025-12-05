package mx.asignacion.cine;

public class Pelicula {
    private String nombre;
    private String hora;
    private boolean[][] asientos; // 4x4 grid
    private double precio;

    public Pelicula(String nombre, String hora, double precio) {
        this.nombre = nombre;
        this.hora = hora;
        this.precio = precio;
        this.asientos = new boolean[4][4]; // false = disponible, true = ocupado
    }

    public String getNombre() {
        return nombre;
    }

    public String getHora() {
        return hora;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean[][] getAsientos() {
        return asientos;
    }

    public boolean isAsientoDisponible(int fila, int columna) {
        return !asientos[fila][columna];
    }

    public void ocuparAsiento(int fila, int columna) {
        asientos[fila][columna] = true;
    }

    public int getAsientosDisponibles() {
        int count = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (!asientos[i][j]) count++;
            }
        }
        return count;
    }
}
