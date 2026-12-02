import java.util.Scanner;

public class HitungBalok11 {

    public static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    public static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    public static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int lp = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return lp;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        int p = input.nextInt();
        System.out.print("Masukkan lebar  : ");
        int l = input.nextInt();
        System.out.print("Masukkan tinggi : ");
        int t = input.nextInt();

        int L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang adalah " + L);

        int vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah " + vol);

        int lp = hitungLuasPermukaanBalok(p, l, t);
        System.out.println("Luas Permukaan Balok adalah " + lp);

        input.close();
    }
}