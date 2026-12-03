package pertemuan8;

import java.util.Scanner;

class Biner {
    int angka;

    Biner(int angka) {
        this.angka = angka;
    }

    String konversi() {
        if (angka == 0) return "0";
        String biner = "";
        int sisa = angka;
        while (sisa > 0) {
            biner = (sisa % 2) + biner; // sisa bagi 2 ditaruh di depan
            sisa = sisa / 2;
        }
        return biner;
    }
}

public class Soal3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat: ");
        Biner b = new Biner(in.nextInt());
        System.out.println("Biner: " + b.konversi());
    }
}
