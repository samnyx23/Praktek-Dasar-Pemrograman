import java.util.Scanner;

public class Tugas1 {

    // Rekursif: jumlah N bilangan ganjil pertama
    static int jumlahGanjilRekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            return (2 * n - 1) + jumlahGanjilRekursif(n - 1);
        }
    }

    // Rekursif: mencetak deret 1 + 3 + 5 + ... (urut dari kecil ke besar)
    static void cetakDeretRekursif(int n) {
        if (n > 1) {
            cetakDeretRekursif(n - 1);
            System.out.print(" + ");
        }
        System.out.print(2 * n - 1);
    }

    // Iteratif: jumlah N bilangan ganjil pertama
    static int jumlahGanjilIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += 2 * i - 1;
        }
        return total;
    }

    // Iteratif: mencetak deret
    static void cetakDeretIteratif(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.print(2 * i - 1);
            if (i < n) {
                System.out.print(" + ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println();
        System.out.println("Rekursif:");
        cetakDeretRekursif(n);
        System.out.println(" = " + jumlahGanjilRekursif(n));

        System.out.println();
        System.out.println("Iteratif:");
        cetakDeretIteratif(n);
        System.out.println(" = " + jumlahGanjilIteratif(n));

        sc.close();
    }
}