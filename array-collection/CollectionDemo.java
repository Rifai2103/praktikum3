import java.util.ArrayList;

public class CollectionDemo { 
    public static void main(String[] args) {
        ArrayList<String> buah = new ArrayList<>(); 

        buah.add("Apel");
        buah.add("Mangga");
        buah.add("Jeruk");

        buah.add(1, "Pisang");

        System.out.println("Buah pertama: " + buah.get(0));

        for (String b : buah) {
            System.out.println(b);
        }

        buah.remove("Jeruk");
        System.out.println("Setelah dihapus: " + buah);
    }
}