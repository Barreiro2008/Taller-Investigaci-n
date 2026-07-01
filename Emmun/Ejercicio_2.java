package emun;
public class Ejercicio_2 {
    enum Nivel {
        BAJO, MEDIO, ALTO
    }

    public static void main(String[] args) {
        Nivel nivel = Nivel.ALTO;
        switch (nivel) {
            case BAJO:
                System.out.println("Nivel bajo");
                break;
            case MEDIO:
                System.out.println("Nivel medio");
                break;
            case ALTO:
                System.out.println("Nivel alto");
                break;
        }
    }
}
