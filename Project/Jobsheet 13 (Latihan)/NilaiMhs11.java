import java.util.Scanner;

public class NilaiMhs11 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static double inputNilai(Scanner sc, String pesan) {
        double nilai;
        do {
            System.out.print(pesan);
            nilai = sc.nextDouble();
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai harus antara 0 - 100, ulangi!");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lanjut;

        do {
            totalMahasiswa++;
            System.out.println("\n=== DATA MAHASISWA KE-" + totalMahasiswa + " ===");
            System.out.print("Nama Mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilai(sc, "Nilai Kuis (0-100): ");
            double uts = inputNilai(sc, "Nilai UTS (0-100): ");
            double uas = inputNilai(sc, "Nilai UAS (0-100): ");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilai(sc, "Nilai Tugas " + i + " (0-100): ");
            }
            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.println("\n--- Hasil Mahasiswa ---");
            System.out.println("Nama        : " + nama);
            System.out.println("Nilai Akhir : " + String.format("%.2f", na));
            System.out.println("Status      : " + status);

            sc.nextLine();
            System.out.print("\nTambah mahasiswa? (y/t): ");
            lanjut = sc.nextLine();

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP AKHIR KELAS ===");
        System.out.println("Total Mahasiswa : " + totalMahasiswa);
        System.out.println("Jumlah Lulus    : " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus: " + jumlahTidakLulus);

        sc.close();
    }
}