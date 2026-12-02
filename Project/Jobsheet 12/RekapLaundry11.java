import java.util.Scanner;

public class RekapLaundry11 {

    public static void inputData(int[][] data, Scanner sc, String[] layanan, String[] hari) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Input data cucian untuk " + layanan[i] + ":");
            for (int j = 0; j < hari.length; j++) {
                System.out.print("  " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    public static void tampilkanTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("\n=========================================================================================");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-10s", h);
        }
        System.out.println();
        System.out.println("-----------------------------------------------------------------------------------------");

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], harga[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("=========================================================================================");
    }

    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    public static void layananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxTotal = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int tot = totalPerLayanan(data, i);
            if (tot > maxTotal) {
                maxTotal = tot;
                idxMax = i;
            }
        }

        System.out.println("Layanan dengan berat cucian tertinggi: " + layanan[idxMax] + " (" + maxTotal + " kg)");
    }

    public static int hariTersibuk(int[][] data) {
        int numHari = data[0].length;
        int idxHariMax = 0;
        int maxTotalHari = 0;

        for (int j = 0; j < numHari; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxTotalHari) {
                maxTotalHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    public static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n--- Rekap Pendapatan Laundry ---");
        int totalSeluruhnya = 0;

        for (int i = 0; i < layanan.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];
            totalSeluruhnya += pendapatan;
            System.out.println(layanan[i] + ": " + totalBerat + " kg x Rp " + harga[i] + " = Rp " + pendapatan);
        }

        System.out.println("Total Pendapatan 6 Hari: Rp " + totalSeluruhnya);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] layananStatis = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] hargaStatis = {6000, 8000, 5000, 12000};
        String[] hariStatis = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

        int[][] dataStatis = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };

        System.out.println("=== REKAP LAUNDRY PAK RUDI (DATA DEFAULT) ===");
        tampilkanTabel(dataStatis, layananStatis, hargaStatis, hariStatis);
        layananTertinggi(dataStatis, layananStatis);

        int idxHari = hariTersibuk(dataStatis);
        System.out.println("Hari tersibuk: " + hariStatis[idxHari]);

        hitungPendapatan(dataStatis, layananStatis, hargaStatis);

        System.out.print("\nApakah ingin menginputkan data dinamis sendiri (y/n)? ");
        String pilih = sc.nextLine();

        if (pilih.equalsIgnoreCase("y")) {
            System.out.print("Masukkan jumlah layanan: ");
            int numLayanan = sc.nextInt();
            System.out.print("Masukkan jumlah hari   : ");
            int numHari = sc.nextInt();
            sc.nextLine();

            String[] layananDinamis = new String[numLayanan];
            int[] hargaDinamis = new int[numLayanan];

            for (int i = 0; i < numLayanan; i++) {
                System.out.print("Nama layanan ke-" + (i + 1) + ": ");
                layananDinamis[i] = sc.nextLine();
                System.out.print("Harga/kg " + layananDinamis[i] + ": ");
                hargaDinamis[i] = sc.nextInt();
                sc.nextLine();
            }

            String[] hariDinamis = new String[numHari];
            for (int j = 0; j < numHari; j++) {
                hariDinamis[j] = "Hari ke-" + (j + 1);
            }

            int[][] dataDinamis = new int[numLayanan][numHari];
            inputData(dataDinamis, sc, layananDinamis, hariDinamis);

            tampilkanTabel(dataDinamis, layananDinamis, hargaDinamis, hariDinamis);
            layananTertinggi(dataDinamis, layananDinamis);
            int idxHariDyn = hariTersibuk(dataDinamis);
            System.out.println("Hari tersibuk: " + hariDinamis[idxHariDyn]);
            hitungPendapatan(dataDinamis, layananDinamis, hargaDinamis);
        }

        sc.close();
    }
}