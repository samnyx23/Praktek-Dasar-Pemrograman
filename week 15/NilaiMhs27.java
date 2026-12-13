import java.util.Scanner;

public class NilaiMhs27 {

    // Function 1: menghitung Nilai Akhir
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    // Function 2: menentukan status kelulusan
    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        }
        return "TIDAK LULUS";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lagi;

        do {
            System.out.println();
            System.out.print("Nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis, uts, uas;

            // Input + validasi Kuis
            do {
                System.out.print("Nilai Kuis (0-100): ");
                kuis = sc.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (kuis < 0 || kuis > 100);

            // Input + validasi UTS
            do {
                System.out.print("Nilai UTS (0-100): ");
                uts = sc.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uts < 0 || uts > 100);

            // Input + validasi UAS
            do {
                System.out.print("Nilai UAS (0-100): ");
                uas = sc.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uas < 0 || uas > 100);

            // Input + validasi 5 nilai Tugas
            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                double tugas;
                do {
                    System.out.print("Nilai Tugas " + i + " (0-100): ");
                    tugas = sc.nextDouble();
                    if (tugas < 0 || tugas > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (tugas < 0 || tugas > 100);
                totalTugas += tugas;
            }
            double rataTugas = totalTugas / 5;

            // Panggil function dari main
            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            System.out.println("--------------------------------");
            System.out.println("Nama        : " + nama);
            System.out.println("Rata Tugas  : " + rataTugas);
            System.out.println("Nilai Akhir : " + nilaiAkhir);
            System.out.println("Status      : " + status);
            System.out.println("--------------------------------");

            // Update counter
            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = sc.next();
            sc.nextLine(); // membuang sisa enter agar input nama berikutnya tidak kosong

        } while (lagi.equalsIgnoreCase("y"));

        // Ringkasan akhir
        System.out.println();
        System.out.println("===== REKAP KELAS =====");
        System.out.println("Jumlah mahasiswa : " + jumlahMhs);
        System.out.println("Jumlah lulus     : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}