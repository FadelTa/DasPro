import java.util.Scanner;

public class Tugas1_11 {
    static int sumRekursifGanjil(int n, int current, int count) {
        if (count == n) {
            System.out.print(current);
            return current;
        } else {
            System.out.print(current + " + ");
            return current + sumRekursifGanjil(n, current + 2, count + 1);
        }
    }

    static void sumIteratifGanjil(int n) {
        int total = 0;
        int bil = 1;
        for (int i = 1; i <= n; i++) {
            System.out.print(bil);
            if (i < n) {
                System.out.print(" + ");
            }
            total += bil;
            bil += 2;
        }
        System.out.println(" = " + total);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = input.nextInt();

        System.out.println();
        System.out.println("Rekursif:");
        int totalRekursif = sumRekursifGanjil(n, 1, 1);
        System.out.println(" = " + totalRekursif);

        System.out.println();
        System.out.println("Iteratif:");
        sumIteratifGanjil(n);

        input.close();
    }
}
