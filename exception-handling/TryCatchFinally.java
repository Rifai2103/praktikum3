public class TryCatchFinally {
    public static void main(String[] args) {
        try {
            int hasil = 10 / 0; // Error: division by zero
            System.out.println("Hasil: " + hasil);
        } catch (ArithmeticException e) {
            System.out.println("Terjadi error: Tidak bisa membagi dengan nol!");
        } finally {
            System.out.println("Blok finally selalu dijalankan.");
        }
    }
}

