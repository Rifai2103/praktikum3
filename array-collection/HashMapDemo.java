import java.util.HashMap;

public class HashMapDemo { 
    public static void main(String[] args) {
        HashMap<String, String> ibukota = new HashMap<>(); 

        ibukota.put("Indonesia", "Jakarta");
        ibukota.put("Jepang", "Tokyo");
        ibukota.put("Prancis", "Paris");

        System.out.println("Ibukota Jepang: " + ibukota.get("Jepang"));

        for (String negara : ibukota.keySet()) {
            System.out.println("Negara: " + negara + ", Ibukota: " + ibukota.get(negara));
        }
    }
}