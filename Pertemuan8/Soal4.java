package pertemuan8;

class Kasir {
    double harga;
    int jumlah;
    double diskon;
    double total;

    Kasir(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
        this.total = harga;
    }

    Kasir(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
        this.total = harga * jumlah;
    }

    Kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
        double subtotal = harga * jumlah;
        this.total = subtotal - (subtotal * diskon / 100);
    }

    void tampil() {
        System.out.println("Harga   : " + harga);
        System.out.println("Jumlah  : " + jumlah);
        System.out.println("Diskon  : " + diskon + "%");
        System.out.println("Total   : " + total);
        System.out.println("-------------------");
    }
}

public class Soal4 {
    public static void main(String[] args) {
        Kasir k1 = new Kasir(10000);
        Kasir k2 = new Kasir(10000, 3);
        Kasir k3 = new Kasir(10000, 3, 10);
        k1.tampil();
        k2.tampil();
        k3.tampil();
    }
}