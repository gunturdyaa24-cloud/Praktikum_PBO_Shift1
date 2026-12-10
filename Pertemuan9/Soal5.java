package pertemuan9;

class Produk {
    public String judul;
    public String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik extends Produk {
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }
    public String getInfoProduk() {
        return "Komik: " + judul + ", penulis: " + penulis;
    }
}

class Games extends Produk {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }
    public String getInfoProduk() {
        return "Games: " + judul + ", penulis: " + penulis;
    }
}

public class Soal5 {
    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games games = new Games("Mobile Legends", "Moonton");

        System.out.println(komik.getInfoProduk());
        System.out.println(games.getInfoProduk());
    }
}
