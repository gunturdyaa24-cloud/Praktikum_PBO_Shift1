package pertemuan8;

import java.util.Scanner;

class Faktorial {
    int n;

    Faktorial(int n) {
        this.n = n;
    }

    long hitung() {
        long hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }
}

public class Soal1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        Faktorial f = new Faktorial(in.nextInt());
        System.out.println("Hasil faktorial: " + f.hitung());
    }
}
