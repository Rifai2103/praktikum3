package service; 

import model.Produk; 

public class KeranjangBelanja {
    private double total = 0;

    public void tambahProduk(Produk p) {
        total += p.getHarga();
        System.out.println(p.getHarga() + " ditambahkan ke keranjang.");
    }

    public void tampilkanTotal() {
        System.out.println("Total belanja: Rp " + total);
    }
}
