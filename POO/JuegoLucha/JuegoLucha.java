import java.util.Scanner;

public class JuegoLucha {
    private Personaje jugador1;
    private Personaje jugador2;
    private Scanner scanner;

    // Armas generales: cualquier personaje puede usarlas
    private Arma[] arsenal = {
        new Arma("Abanicos de acero", 24),
        new Arma("Bastón luminoso", 27),
        new Arma("Lanzador de ciclones", 30),
        new Arma("Espada larga", 24),
        new Arma("Guanteletes con garras", 27),
        new Arma("Cuchillas Tarkatan", 30),
        new Arma("Kunai con cadena", 24),
        new Arma("Katanas", 27),
        new Arma("Fuego", 30),
        new Arma("Nunchaku", 24),
        new Arma("Espada de dragón", 27),
        new Arma("Cadenas Houan", 30)
    };

    public JuegoLucha(Scanner scanner) {
        this.scanner = scanner;
    }

    // Pide un número entre 1 y max, y repite si está fuera de ese rango
    private int leerOpcion(int max) {
        System.out.print("Opción: ");
        int opcion = scanner.nextInt();
        while (opcion < 1 || opcion > max) {
            System.out.print("Opción no válida, intenta otra vez: ");
            opcion = scanner.nextInt();
        }
        return opcion;
    }

    private Personaje seleccionarPersonaje(int numeroJugador) {
        System.out.println("Jugador " + numeroJugador + ", elige tu personaje:");
        System.out.println("1. Kitana");
        System.out.println("2. Mileena");
        System.out.println("3. Scorpion");
        System.out.println("4. Liu Kang");

        int opcion = leerOpcion(4);
        if (opcion == 1) {
            return new Kitana();
        } else if (opcion == 2) {
            return new Mileena();
        } else if (opcion == 3) {
            return new Scorpion();
        } else {
            return new LiuKang();
        }
    }

    private void equiparArmas(Personaje personaje) {
        System.out.println("Arsenal:");
        for (int i = 0; i < arsenal.length; i++) {
            System.out.println((i + 1) + ". " + arsenal[i].getNombre()
                    + " (daño 10-" + arsenal[i].getDano() + ")");
        }
        for (int i = 0; i < 3; i++) {
            System.out.println("Escoge el arma " + (i + 1) + " para " + personaje.getNombre());
            personaje.ponerArma(i, arsenal[leerOpcion(arsenal.length) - 1]);
        }
    }

    private void seleccionarArma(Personaje personaje) {
        Arma[] armas = personaje.getArmas();
        System.out.println("Elige un arma:");
        for (int i = 0; i < armas.length; i++) {
            System.out.println((i + 1) + ". " + armas[i].getNombre()
                    + " (daño 10-" + armas[i].getDano() + ")");
        }
        personaje.elegirArma(leerOpcion(armas.length) - 1);
    }

    public void iniciarPelea() {
        System.out.println("=== MORTAL KOMBAT ===");
        jugador1 = seleccionarPersonaje(1);
        equiparArmas(jugador1);
        jugador2 = seleccionarPersonaje(2);
        equiparArmas(jugador2);

        System.out.println("¡La pelea comienza entre " + jugador1.getNombre()
                + " (J1) y " + jugador2.getNombre() + " (J2)!");

        while (jugador1.estaVivo() && jugador2.estaVivo()) {
            turno(jugador1, jugador2, 1);
            if (jugador2.estaVivo()) {
                turno(jugador2, jugador1, 2);
            }
        }

        if (jugador1.estaVivo()) {
            System.out.println("¡" + jugador1.getNombre() + " (Jugador 1) ha ganado la pelea!");
        } else {
            System.out.println("¡" + jugador2.getNombre() + " (Jugador 2) ha ganado la pelea!");
        }
    }

    private void turno(Personaje atacante, Personaje defensor, int numeroJugador) {
        System.out.println("--- Turno del Jugador " + numeroJugador + ": "
                + atacante.getNombre() + " (vida: " + atacante.getPuntosDeVida() + ") ---");
        seleccionarArma(atacante);
        atacante.atacar(defensor);
        System.out.println(defensor.getNombre() + " ahora tiene "
                + defensor.getPuntosDeVida() + " puntos de vida.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        new JuegoLucha(scanner).iniciarPelea();
        scanner.close();
    }
}