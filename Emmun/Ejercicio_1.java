
package enumm;

public class Ejercicio_1 {
    enum Mes {
        ENERO, FEBRERO, MARZO, ABRIL, MAYO, JUNIO, JULIO, AGOSTO, SEPTIEMBRE, OCTUBRE, NOVIEMBRE, DICIEMBRE
    }

    public static void main(String[] args) {
        Mes actual = Mes.MARZO;
        System.out.println("Mes actual: " + actual);
    }
}