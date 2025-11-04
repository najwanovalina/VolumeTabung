import java.util.Scanner;

public class volumeTabung {
    static double hitungVolume(int r, int t) {
        double phi = 3.14;
        return phi * r * r * t;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Masukkan jari jari tabung:");
        int r = in.nextInt();
        System.out.println("Masukkan tinggi tabung:");
        int t = in.nextInt();
        double volume = hitungVolume(r, t);
        System.out.println("Hasil penjumlahan volume tabung adalah:" + volume);
        in.close();
    }

}
