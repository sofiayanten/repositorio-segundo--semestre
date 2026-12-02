public class Arma {
    private String nombre;
    private int dano; // Daño máximo del arma (entre 10 y 30)

    public Arma(String nombre, int dano) {
        this.nombre = nombre;
        this.dano = dano;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDano() {
        return dano;
    }
} 