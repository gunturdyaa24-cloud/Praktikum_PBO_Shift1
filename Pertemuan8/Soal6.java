package pertemuan8;

class Hasil {
    double rataRata;

    Hasil(double rataRata) {
        this.rataRata = rataRata;
    }
}

class Nilai {
    int[] data;

    // constructor menerima sejumlah nilai
    Nilai(int... data) {
        this.data = data;
    }

    // method mengembalikan OBJEK (bukan angka biasa)
    Hasil hitungRataRata() {
        int jumlah = 0;
        for (int n : data) {
            jumlah += n;
        }
        return new Hasil((double) jumlah / data.length);
    }
}

public class Soal6 {
    public static void main(String[] args) {
        Nilai n = new Nilai(80, 90, 75, 85);
        Hasil h = n.hitungRataRata();
        System.out.println("Rata-rata: " + h.rataRata);
    }
}