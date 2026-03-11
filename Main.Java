import java.util.Date;

public class Main {

    public static void main(String[] args) {

        Jugador j1 = new Jugador(1, "Messi", 10, new Date(), 1.70f, 67f, "Inter Miami");
        Jugador j2 = new Jugador(2, "Cristiano", 7, new Date(), 1.87f, 83f, "Al Nassr");
        Jugador j3 = new Jugador(3, "Neymar", 11, new Date(), 1.75f, 68f, "Al Hilal");

        System.out.println("Jugador 1: " + j1.name + " - " + j1.equipo);
        System.out.println("Jugador 2: " + j2.name + " - " + j2.equipo);
        System.out.println("Jugador 3: " + j3.name + " - " + j3.equipo);

        j1.correr();
        j1.patear(80, "derecha");
        j1.pasar(j2, 1.0f);
    }
}