import java.util.Scanner;

public class Pegawai_11 {

    public static int cariJamTerbanyak(int[] jamKerjaPegawai) {
        int max = jamKerjaPegawai[0];
        for (int jam : jamKerjaPegawai) {
            if (jam > max) {
                max = jam;
            }
        }
        return max;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\nPegawai ke-" + (i + 1));
            System.out.print("Nama pegawai: ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                int jam;
                do {
                    System.out.print("Jam kerja Hari " + (j + 1) + " (0-12): ");
                    jam = sc.nextInt();
                    if (jam < 0 || jam > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jam < 0 || jam > 12);
                jamKerja[i][j] = jam;
            }
            sc.nextLine();
        }

        System.out.println("\n=== REKAP JAM KERJA PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }
            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String statusLembur = tentukanStatusLembur(totalJam);

            System.out.println("Nama            : " + nama[i]);
            System.out.println("Total Jam Kerja : " + totalJam + " jam");
            System.out.println("Jam Terbanyak   : " + jamTerbanyak + " jam/hari");
            System.out.println("Status          : " + statusLembur);
            System.out.println("---------------------------------");
        }

        System.out.println("\n=== REKAP TOTAL JAM KERJA PER HARI ===");
        int[] totalPerHari = new int[5];
        int hariTerbesarIndex = 0;

        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < jumlahPegawai; i++) {
                totalPerHari[j] += jamKerja[i][j];
            }
            System.out.println("Hari " + (j + 1) + ": " + totalPerHari[j] + " jam");
            if (totalPerHari[j] > totalPerHari[hariTerbesarIndex]) {
                hariTerbesarIndex = j;
            }
        }

        System.out.println("Hari dengan total jam kerja tertinggi: Hari " + (hariTerbesarIndex + 1) + " (" + totalPerHari[hariTerbesarIndex] + " jam)");

        sc.close();
    }
}