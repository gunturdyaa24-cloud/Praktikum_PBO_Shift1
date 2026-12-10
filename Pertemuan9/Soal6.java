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
    public int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }
    public String getInfoProduk() {
        return "Komik: " + judul + ", penulis: " + penulis
                + ", " + jumlahHalaman + " halaman";
    }
}

class Games extends Produk {
    public int waktuMain;

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }
    public String getInfoProduk() {
        return "Games: " + judul + ", penulis: " + penulis
                + ", waktu main " + waktuMain + " jam";
    }
}

public class Soal6 {
    public static void main(String[] args) {
        Komik komik = new Komik(200, "Naruto", "Masashi Kishimoto");
        Games games = new Games(50, "Mobile Legends", "Moonton");

        System.out.println(komik.getInfoProduk());
        System.out.println(games.getInfoProduk());
    }
}
