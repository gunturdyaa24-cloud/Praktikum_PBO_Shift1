package pertemuan8;

class Barisan {
    static void isi(int[] arr) {
        arr[0] = 6;
        for (int i = 1; i < arr.length; i++) {
            arr[i] = arr[i - 1] * 2;
        }
    }
}

public class Soal7 {
    public static void main(String[] args) {
        int[] barisan = new int[5];
        Barisan.isi(barisan);

        for (int x : barisan) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}