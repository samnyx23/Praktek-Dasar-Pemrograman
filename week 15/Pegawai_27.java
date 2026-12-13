import java.util.Scanner;

public class Pegawai_27 {

    // Function 1: mencari jam kerja terbanyak dalam sehari (satu pegawai)
    public static int cariJamTerbanyak(int[] jamKerja) {
        int terbanyak = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbanyak) {
                terbanyak = jamKerja[i];
            }
        }
        return terbanyak;
    }

    // Function 2: menentukan status lembur dari total jam kerja
    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        }
        return "TIDAK LEMBUR";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine(); // membuang sisa enter

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        // ===== INPUT DATA =====
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println();
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                boolean valid;
                do {
                    System.out.print("  Jam kerja hari " + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextInt();

                    valid = (jamKerja[i][j] >= 0 && jamKerja[i][j] <= 12);
                    if (!valid) {
                        System.out.println("  Jam tidak valid, ulangi!");
                    }
                } while (!valid);
            }
            sc.nextLine(); // membuang sisa enter sebelum input nama berikutnya
        }

        // ===== PROSES & TAMPILKAN PER PEGAWAI =====
        int[] totalPerHari = new int[5];

        System.out.println();
        System.out.println("===== REKAP PER PEGAWAI =====");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalPegawai = 0;

            for (int j = 0; j < 5; j++) {
                totalPegawai += jamKerja[i][j];
                totalPerHari[j] += jamKerja[i][j]; // jumlahkan per kolom (hari)
            }

            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalPegawai);

            System.out.println("Nama            : " + nama[i]);
            System.out.println("Total jam kerja : " + totalPegawai);
            System.out.println("Jam terbanyak   : " + terbanyak);
            System.out.println("Status          : " + status);
            System.out.println();
        }

        // ===== TOTAL PER HARI & HARI TERTINGGI =====
        System.out.println("===== TOTAL JAM KERJA PER HARI =====");
        int indeksTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + " : " + totalPerHari[j]);
            if (totalPerHari[j] > totalPerHari[indeksTertinggi]) {
                indeksTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: hari "
                + (indeksTertinggi + 1) + " (" + totalPerHari[indeksTertinggi] + " jam)");

        sc.close();
    }
}