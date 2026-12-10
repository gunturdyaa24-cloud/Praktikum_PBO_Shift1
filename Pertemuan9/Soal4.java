package pertemuan9;

class Hewan {
    public String nama;

    public void makan() {
        System.out.println(nama + " sedang makan");
    }
}

class Kucing extends Hewan {
    public String display() {
        return nama;
    }
}

public class Soal4 {
    public static void main(String[] args) {
        Kucing kucing = new Kucing();
        kucing.nama = "Tom";
        kucing.makan();
        System.out.println("Nama hewan: " + kucing.display());
    }
}
