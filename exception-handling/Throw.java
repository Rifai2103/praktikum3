public class Throw {
    public static void cekUmur(int umur) {
        if (umur < 18) {
            throw new ArithmeticException("Akses ditolak! Umur harus 18+");
        } else {
            System.out.println("Akses diberikan.");
        }
    }

    public static void main(String[] args) {
        cekUmur(15); 
    }
}
