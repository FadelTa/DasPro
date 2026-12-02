import java.util.Scanner;

public class Kafe11 {

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga11(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        if (pilihanMenu < 1 || pilihanMenu > hargaItems.length) {
            System.out.println("Menu tidak tersedia");
            return 0;
        }
        return hargaItems[pilihanMenu - 1] * banyakItem;
    }

    public static double hitungDiskon(int total, String kodePromo, boolean isMember) {
        double persentaseDiskon = 0;
        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            persentaseDiskon += 0.50;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            persentaseDiskon += 0.30;
        } else if (!kodePromo.equals("-")) {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persentaseDiskon += 0.10;
        }

        return total * persentaseDiskon;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("Apakah member (y/n)? ");
        boolean isMember = sc.nextLine().equalsIgnoreCase("y");
        System.out.print("Masukkan jam kunjung (0-23): ");
        int jamKunjung = sc.nextInt();
        sc.nextLine();

        Menu(nama, isMember, jamKunjung);

        int totalKeseluruhan = 0;
        boolean lanjut = true;

        while (lanjut) {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan (0 untuk selesai): ");
            int pilihanMenu = sc.nextInt();
            if (pilihanMenu == 0) {
                lanjut = false;
                break;
            }

            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();

            int totalSub = hitungTotalHarga11(pilihanMenu, banyakItem);
            totalKeseluruhan += totalSub;
        }
        sc.nextLine();

        System.out.print("Masukkan kode promo (masukkan - jika tidak ada): ");
        String kodePromo = sc.nextLine();

        double diskon = hitungDiskon(totalKeseluruhan, kodePromo, isMember);
        double totalBayar = totalKeseluruhan - diskon;

        System.out.println("\n===== REKAP PEMBAYARAN =====");
        System.out.println("Total harga : Rp " + totalKeseluruhan);
        System.out.println("Besar diskon: Rp " + (int) diskon);
        System.out.println("Total bayar : Rp " + (int) totalBayar);

        sc.close();
    }
}