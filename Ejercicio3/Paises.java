import java.util.HashMap;

public class Paises {

    public static void main(String[] args) {
        
        HashMap<String, String> paises = new HashMap<>();

        paises.put("Francia", "Paris");
        paises.put("Colombia", "Bogotá");
        paises.put("Italia", "Roma");
        paises.put("Ecuador", "Quito");

        System.out.println();
        System.out.println(paises);
        System.out.println();

        for (String pais : paises.keySet()) {
            System.out.println(pais + " y Su Capital es " + paises.get(pais));
        }

        System.out.println();

        String elmejorpais = "Colombia";

        String colombia = paises.get("Colombia");
        System.out.println(elmejorpais + " y Su Capital es " + colombia);
    }
}