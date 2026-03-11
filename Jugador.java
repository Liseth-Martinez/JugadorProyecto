Import java.util.Date;

public class Jugador {

    int id;
    String name;
    int dorsal;
    Date nacimiento;
    float altura;
    float peso;
    String equipo;

    public Jugador(int id, String name, int dorsal, Date nacimiento, float altura, float peso, String equipo) {
        this.id = id;
        this.name = name;
        this.dorsal = dorsal;
        this.nacimiento = nacimiento;
        this.altura = altura;
        this.peso = peso;
        this.equipo = equipo;
    }

    public void correr() {
        System.out.println(name + " está corriendo");
    }

    public boolean patear(float potencia, String direccion) {
        System.out.println(name + " patea con potencia " + potencia + " hacia " + direccion);
        return true;
    }

    public boolean pasar(Jugador receptor, float fuerza) {
        System.out.println(name + " pasa el balón a " + receptor.name + " con fuerza " + fuerza);
        return true;
    }
}