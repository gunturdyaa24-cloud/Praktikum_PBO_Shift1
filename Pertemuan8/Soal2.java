package pertemuan8;

import java.util.Scanner;

class Pangkat {
    int basis, eksponen;

    Pangkat(int basis, int eksponen) {
        this.basis = basis;
        this.eksponen = eksponen;
    }

    long hitung() {
        long hasil = 1;
        for (int i = 1; i <= eksponen; i++) {
            hasil *= basis;
        }
        return hasil;
    }
}

public class Soal2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan basis: ");
        int b = in.nextInt();
        System.out.print("Masukkan pangkat: ");
        int e = in.nextInt();

        Pangkat p = new Pangkat(b, e);
        System.out.println(b + " pangkat " + e + " = " + p.hitung());
    }
}
