import java.util.Scanner;

public class Tugas2 {

    // Rekursif: menghitung harga setelah diskon 10% sebanyak 'tahap' kali
    static double hitungDiskon(double harga, int tahap) {
        if (tahap == 0) {
            return harga;                                   // base case
        } else {
            double hargaSebelumnya = hitungDiskon(harga, tahap - 1);
            double hargaSekarang = hargaSebelumnya * 0.9;   // diskon 10%
            System.out.printf("Harga setelah diskon tahap %d: Rp%.2f%n", tahap, hargaSekarang);
            return hargaSekarang;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahap = sc.nextInt();

        System.out.println();
        double hargaAkhir = hitungDiskon(hargaAwal, tahap);

        System.out.println();
        System.out.printf("Harga akhir: Rp%.2f%n", hargaAkhir);

        sc.close();
    }
}