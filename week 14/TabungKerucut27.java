import java.util.Scanner;

public class TabungKerucut27 {

    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;          // memanggil luasLingkaran
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;        // memanggil volumeTabung
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\n===== MENU BANGUN RUANG =====");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();

            if (pilih >= 1 && pilih <= 4) {
                System.out.print("Masukkan jari-jari (r): ");
                double r = sc.nextDouble();
                double t = 0;
                if (pilih != 1) {
                    System.out.print("Masukkan tinggi (t): ");
                    t = sc.nextDouble();
                }

                double hasil;
                String nama;
                if (pilih == 1) {
                    hasil = luasLingkaran(r);
                    nama = "Luas lingkaran";
                } else if (pilih == 2) {
                    hasil = volumeTabung(r, t);
                    nama = "Volume tabung";
                } else if (pilih == 3) {
                    hasil = luasPermukaanTabung(r, t);
                    nama = "Luas permukaan tabung";
                } else {
                    hasil = volumeKerucut(r, t);
                    nama = "Volume kerucut";
                }
                System.out.printf("%s = %.2f%n", nama, hasil);
            } else if (pilih != 0) {
                System.out.println("Menu tidak tersedia");
            }
        } while (pilih != 0);

        System.out.println("Program selesai.");

        sc.close();
    }
}