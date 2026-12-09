import java.util.Scanner;

public class Percobaan3_11 {
    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return saldo;
        } else {
            return 1.11 * hitungLaba(saldo, tahun - 1);
        }
    }

    static double hitungLabaCustom(double saldo, double persenLaba, int tahun) {
        if (tahun == 0) {
            return saldo;
        } else {
            return (1 + persenLaba / 100.0) * hitungLabaCustom(saldo, persenLaba, tahun - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal;
        int tahun;

        System.out.print("Jumlah saldo awal : ");
        saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun) : ");
        tahun = sc.nextInt();

        System.out.println("Jumlah saldo setelah " + tahun + " tahun (laba 11%): " + hitungLaba(saldoAwal, tahun));

        System.out.println("--- Pengujian Modifikasi Persentase ---");
        System.out.println("Saldo awal Rp100.000, 3 tahun, Laba 5%  : Rp" + hitungLabaCustom(100000, 5, 3));
        System.out.println("Saldo awal Rp100.000, 3 tahun, Laba 10% : Rp" + hitungLabaCustom(100000, 10, 3));

        sc.close();
    }
}
