import java.util.HashMap;
import java.util.Map;

public class Ejercicio_1 {
    public static void main(String[] args) {
        Map<String, String> paises = new HashMap<>();
        paises.put("México", "CDMX");
        paises.put("Colombia", "Bogotá");
        paises.put("Argentina", "Buenos Aires");
        for (Map.Entry<String, String> entry : paises.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}
