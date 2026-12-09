import java.util.Scanner;

public class Tugas2_11 {
    static double hitungDiskonRekursif(double harga, int tahapTotal, int tahapSaatIni) {
        if (tahapSaatIni > tahapTotal) {
            return harga;
        }
        double hargaSetelAhDiskon = harga * 0.90;
        System.out.printf("Harga setelah diskon tahap %d: Rp%.2f\n", tahapSaatIni, hargaSetelAhDiskon);
        return hitungDiskonRekursif(hargaSetelAhDiskon, tahapTotal, tahapSaatIni + 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan harga awal: ");
        double hargaAwal = input.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahapan = input.nextInt();

        System.out.println();
        double hargaAkhir = hitungDiskonRekursif(hargaAwal, tahapan, 1);
        System.out.println();
        System.out.printf("Harga akhir: Rp%.2f\n", hargaAkhir);

        input.close();
    }
}
