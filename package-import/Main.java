import model.Produk; 
import service.KeranjangBelanja; 

public class Main {
    public static void main(String[] args) {
        Produk p1 = new Produk("Buku", 50000);
        Produk p2 = new Produk("Pulpen", 7000);

        KeranjangBelanja keranjang = new KeranjangBelanja();
        
        p1.tampilkanInfo();
        p2.tampilkanInfo();

        keranjang.tambahProduk(p1);
        keranjang.tambahProduk(p2);

        keranjang.tampilkanTotal();
    }
}
