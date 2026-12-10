package pertemuan9;

class Kubus {
    private double sisi;

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }
    public double getSisi() {
        return sisi;
    }
    public double volume() {
        return sisi * sisi * sisi;
    }
}

public class Soal3 {
    public static void main(String[] args) {
        Kubus k = new Kubus();
        k.setSisi(5);
        System.out.println("Volume kubus = " + k.volume());
    }
}
