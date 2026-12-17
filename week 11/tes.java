import java.util.Scanner;

public class tes {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        String[] makanan = {"Nasi Goreng", "Mie Goreng", "Ayam geprek", "Bakso"};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[] harga ={15000, 12000, 18000, 13000};

        int[][] data = new int[makanan.length][hari.length];

        inputData(makanan, hari, data);

        System.out.println("\n=== REKAP PENJUALAN MAKANAN ===");
        tampilTabel(data, makanan, hari);

        System.out.println("\n=== TOTAL PENJUALAN ===");

        for (int i = 0; i < data.length; i++) {
            System.out.println(makanan[i] + ": "
                    + totalPerMakanan(data, i) + " porsi");
        }

        System.out.println();
        makananTerlaris(makanan, data);

        int idxHari= hariTeramai(data);
        int totalHari = 0;

        for (int i = 0; i < data.length; i++) {
            totalHari += data[i][idxHari];
        }
        System.out.println("Hari tersibuk: " + hari[idxHari] + " (" + totalHari + "Porsi)");

        System.out.println();
        hitungPendapatan(makanan, data, harga);
    }

    static void inputData(String[] makanan, String[] hari, int[][] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.print("Jenis makanan " + makanan[i] + " (" + hari[0] + "s/d " 
                    + hari[hari.length - 1] + ", pisahkan lewat spasi): ");
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = sc.nextInt();
            }        
        }
    }

    static void tampilTabel(int[][] data, String[] makanan, String[] hari) {
        System.out.printf("%-18s", "Nama makanan");
        for (int i = 0; i < hari.length; i++) {
            System.out.printf("%10s",  hari[i]);
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", makanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%10d", data[i][j]);
            }

            System.out.println();
        }
    }

    static int totalPerMakanan(int[][] data, int idxMakanan) {
        int total = 0;
        for (int i = 0; i < data[idxMakanan].length; i++) {
            total += data[idxMakanan][i];
        }

        return total;
    }

    static void makananTerlaris(String[] makanan, int[][] data) {
        int idxMax = 0;
        for (int i = 0; i < data.length; i++) {
            if (totalPerMakanan(data, i) > totalPerMakanan(data, idxMax)) {
                idxMax = i;
            }
            System.out.println("Makanan terlaris " + makanan[idxMax] + "( " 
                + totalPerMakanan(data, idxMax) + "Porsi)");
        }
    }

    static int hariTeramai(int[][] data) {
        int idxMax = 0;
        int totalMax = 0;
        for (int i = 0; i < data[0].length; i++) {
            int total = 0;
            for (int j = 0; j < data.length; j++) {
                total += data[j][i];
            }
            if (total > totalMax) {
                totalMax = total;
                idxMax = i;
            }
        }

        return idxMax;
    }

    static void hitungPendapatan(String[] makanan, int[][] data, int[] harga) {
        int totalPendapatan = 0;

        System.out.println("=== Total Pendapatan Tiap Makanan ===");

        for (int i = 0; i < harga.length; i++) {
            int totalMakanan = totalPerMakanan(data, i);
            int pendapatan = totalMakanan * harga[i];

            totalPendapatan += pendapatan;

            System.out.println(makanan[i] + totalMakanan 
                + "Porsi x Rp" + harga[i] + " = Rp" + pendapatan);
        }

        System.out.println("Total pendapatan: " + totalPendapatan);
    }
}
