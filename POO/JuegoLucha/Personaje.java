import java.util.Random;

public abstract class Personaje {
    private static final int MIN_DANO = 10;

    private String nombre;
    private int puntosDeVida;
    private Arma[] armas;
    private Arma armaActual;
    private Random rand = new Random();

    public Personaje(String nombre) {
        this.nombre = nombre;
        this.puntosDeVida = 100;
        this.armas = new Arma[3]; // Espacio para 3 armas
    }

    // Guarda un arma en una de las 3 posiciones
    public void ponerArma(int posicion, Arma arma) {
        armas[posicion] = arma;
    }

    public void elegirArma(int indice) {
        armaActual = armas[indice];
    }

    // Quita entre 10 puntos y el daño máximo del arma elegida
    public void atacar(Personaje oponente) {
        int dano = rand.nextInt(armaActual.getDano() - MIN_DANO + 1) + MIN_DANO;
        System.out.println(nombre + " ataca a " + oponente.getNombre() + " con "
                + armaActual.getNombre() + " causando " + dano + " puntos de daño.");
        oponente.recibirDano(dano);
    }

    public void recibirDano(int dano) {
        puntosDeVida = Math.max(0, puntosDeVida - dano);
    }

    public boolean estaVivo() {
        return puntosDeVida > 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntosDeVida() {
        return puntosDeVida;
    }

    public Arma[] getArmas() {
        return armas;
    }
}