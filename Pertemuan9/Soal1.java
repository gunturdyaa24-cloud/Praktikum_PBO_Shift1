package pertemuan9;

class Hewan {
    protected String jenis;
    protected String contoh;

    public Hewan(String jenis, String contoh) {
        this.jenis = jenis;
        this.contoh = contoh;
    }
    public String getJenis() { return jenis; }
    public String getContoh() { return contoh; }
}

class HewanBerkakiDua extends Hewan {
    public HewanBerkakiDua() {
        super("hewan berkaki dua", "kangguru, ayam, bebek, dll");
    }
}
class HewanBerkakiEnam extends Hewan {
    public HewanBerkakiEnam() {
        super("hewan berkaki enam", "capung, nyamuk, kupu-kupu, dll");
    }
}
class HewanBerkakiEmpat extends Hewan {
    public HewanBerkakiEmpat() {
        super("hewan berkaki empat", "kucing, anjing, kuda, dll");
    }
}
class HewanBerkakiDelapan extends Hewan {
    public HewanBerkakiDelapan() {
        super("hewan berkaki delapan", "kepiting, belalang, laba-laba, dll");
    }
}

public class Soal1 {
    public static void main(String[] args) {
        Hewan[] daftar = {
            new HewanBerkakiDua(),
            new HewanBerkakiEnam(),
            new HewanBerkakiEmpat(),
            new HewanBerkakiDelapan()
        };

        System.out.println("Macam-macam hewan:");
        for (Hewan h : daftar) {
            System.out.println("- " + h.getJenis());
        }

        System.out.println("Contoh hewan:");
        for (Hewan h : daftar) {
            System.out.println("- " + h.getJenis() + ": " + h.getContoh());
        }
    }
}