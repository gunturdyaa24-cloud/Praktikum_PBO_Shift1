package pertemuan8;

class BidangPersegiPanjang {
    int panjang, lebar;

    BidangPersegiPanjang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    int luas() {
        return panjang * lebar;
    }

    // objek BidangPersegiPanjang dipakai sebagai parameter
    static int luasHitam(BidangPersegiPanjang luar, BidangPersegiPanjang dalam) {
        return luar.luas() - dalam.luas();
    }
}

public class Soal5 {
    public static void main(String[] args) {
        BidangPersegiPanjang luar = new BidangPersegiPanjang(10, 5);
        BidangPersegiPanjang dalam = new BidangPersegiPanjang(8, 4);

        System.out.println("Luas bidang hitam: " + BidangPersegiPanjang.luasHitam(luar, dalam));
    }
}
