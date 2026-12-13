# Jobsheet Latihan – Pertemuan 15
**Array 1 Dimensi, Array 2 Dimensi, dan Function**

Mata Kuliah : Dasar Pemrograman 2026
Nama        : Subhan Akbar Mashuri
Kelas       : TI-1D
No. Absen   : 27

---

## Tujuan

- Mereview konsep array 1 dimensi, array 2 dimensi, dan function dalam bahasa Java.
- Memilih struktur array yang tepat (1 dimensi atau 2 dimensi) sesuai kebutuhan studi kasus.
- Memisahkan logika program ke dalam function yang dipanggil dari `main`.

---

## Tugas 1 : Evaluasi Kecepatan Internet Satu Pelanggan

**File:** `Internet27.java`

### Kode Program

```java
import java.util.Scanner;

public class Internet27 {

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total / jumlahBerhasil;
    }

    public static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        }
        return "TIDAK LAYAK";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] hasilUji = new double[5];
        int jumlahGagal = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        double rataRata = hitungRataRata(hasilUji, jumlahGagal);
        String status = tentukanStatus(rataRata);

        System.out.println();
        System.out.println("Jumlah uji gagal : " + jumlahGagal);
        System.out.println("Rata-rata        : " + rataRata + " Mbps");
        System.out.println("Status           : " + status);

        sc.close();
    }
}
```

### Contoh Output

**Kasus 1 (contoh pada soal)**

![Output Percobaan](img/p1-output.png)

```
Uji ke-1 (Mbps): 25
Uji ke-2 (Mbps): 0
Uji ke-3 (Mbps): 30
Uji ke-4 (Mbps): 20
Uji ke-5 (Mbps): 0

Jumlah uji gagal : 2
Rata-rata        : 25.0 Mbps
Status           : LAYAK
```

**Kasus 2 (semua uji gagal)**

![Output Percobaan](img/p1-output.png)

```
Uji ke-1 (Mbps): 0
Uji ke-2 (Mbps): 0
Uji ke-3 (Mbps): 0
Uji ke-4 (Mbps): 0
Uji ke-5 (Mbps): 0

Jumlah uji gagal : 5
Rata-rata        : 0.0 Mbps
Status           : TIDAK LAYAK
```

**Kasus 3 (rata-rata di bawah 20)**

![Output Percobaan](img/p1-output.png)

```
Uji ke-1 (Mbps): 10
Uji ke-2 (Mbps): 15
Uji ke-3 (Mbps): 0
Uji ke-4 (Mbps): 18
Uji ke-5 (Mbps): 12

Jumlah uji gagal : 1
Rata-rata        : 13.75 Mbps
Status           : TIDAK LAYAK
```

### Penjelasan Singkat

- `hasilUji.length - jumlahGagal` menghasilkan jumlah uji yang **berhasil** (5 − 2 = 3 pada contoh).
- Pengecekan `jumlahBerhasil == 0` wajib ada, karena `total / 0` pada tipe `double` menghasilkan `NaN`/`Infinity`, bukan 0 seperti yang diminta soal.
- `tentukanStatus` hanya menerima satu angka (rata-rata), jadi function-nya tidak bergantung pada array. Ini yang membuatnya mudah dipakai ulang.

---

## Tugas 2 : Rekap Jam Kerja Beberapa Pegawai

**File:** `Pegawai_27.java`

### Kode Program

```java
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
```

### Contoh Output (data contoh pada soal, ditambah satu input tidak valid)

![Output Percobaan](img/p1-output.png)

```
Jumlah pegawai: 2

Nama pegawai ke-1: Sari
  Jam kerja hari 1: 8
  Jam kerja hari 2: 9
  Jam kerja hari 3: 15
  Jam tidak valid, ulangi!
  Jam kerja hari 3: 10
  Jam kerja hari 4: 8
  Jam kerja hari 5: 9

Nama pegawai ke-2: Joko
  Jam kerja hari 1: 7
  Jam kerja hari 2: 8
  Jam kerja hari 3: 8
  Jam kerja hari 4: 6
  Jam kerja hari 5: 8

===== REKAP PER PEGAWAI =====
Nama            : Sari
Total jam kerja : 44
Jam terbanyak   : 10
Status          : LEMBUR

Nama            : Joko
Total jam kerja : 37
Jam terbanyak   : 8
Status          : TIDAK LEMBUR

===== TOTAL JAM KERJA PER HARI =====
Hari 1 : 15
Hari 2 : 17
Hari 3 : 18
Hari 4 : 14
Hari 5 : 17
Hari dengan total jam kerja tertinggi: hari 3 (18 jam)
```

### Penjelasan Singkat

- **Isi array 2 dimensi** sesuai tabel pada soal:

  | Indeks Baris | Nama | Hari 1 | Hari 2 | Hari 3 | Hari 4 | Hari 5 |
  |---|---|---|---|---|---|---|
  | 0 | Sari | 8 | 9 | 10 | 8 | 9 |
  | 1 | Joko | 7 | 8 | 8 | 6 | 8 |

- `jamKerja[i]` pada pemanggilan `cariJamTerbanyak(jamKerja[i])` adalah **satu baris** dari array 2 dimensi, yang bertipe `int[]`. Jadi function menerima array 1 dimensi sesuai ketentuan soal.
- Validasi memakai `do-while` karena input harus dibaca **minimal satu kali** sebelum bisa dicek. Variabel `j` tidak bertambah selama input tidak valid, sehingga jam yang diminta ulang adalah hari yang sama.
- `sc.nextLine()` setelah `nextInt()` diperlukan karena `nextInt()` tidak membaca karakter enter. Tanpa itu, nama pegawai berikutnya akan terbaca kosong.
- Total per hari dihitung **per kolom**: `totalPerHari[j] += jamKerja[i][j]`, dikumpulkan sambil memproses tiap pegawai.

---

## Tugas 3 : Rekap Nilai Mahasiswa Menggunakan Function

**File:** `NilaiMhs27.java`

### Analisis Soal


### Kode Program

```java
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
```

### Contoh Output

![Output Percobaan](img/p1-output.png)

```
Nama mahasiswa: Andi
Nilai Kuis (0-100): 80
Nilai UTS (0-100): 70
Nilai UAS (0-100): 75
Nilai Tugas 1 (0-100): 80
Nilai Tugas 2 (0-100): 90
Nilai Tugas 3 (0-100): 70
Nilai Tugas 4 (0-100): 85
Nilai Tugas 5 (0-100): 75
--------------------------------
Nama        : Andi
Rata Tugas  : 80.0
Nilai Akhir : 77.0
Status      : LULUS
--------------------------------
Tambah mahasiswa? (y/t): y

Nama mahasiswa: Budi
Nilai Kuis (0-100): 40
Nilai UTS (0-100): 50
Nilai UAS (0-100): 45
Nilai Tugas 1 (0-100): 50
Nilai Tugas 2 (0-100): 40
Nilai Tugas 3 (0-100): 120
Nilai tidak valid, ulangi!
Nilai Tugas 3 (0-100): 60
Nilai Tugas 4 (0-100): 30
Nilai Tugas 5 (0-100): 45
--------------------------------
Nama        : Budi
Rata Tugas  : 45.0
Nilai Akhir : 44.0
Status      : TIDAK LULUS
--------------------------------
Tambah mahasiswa? (y/t): t

===== REKAP KELAS =====
Jumlah mahasiswa : 2
Jumlah lulus     : 1
Jumlah tidak lulus: 1
```

**Perhitungan manual untuk verifikasi:**

- Andi: `0,35×80 + 0,15×70 + 0,30×75 + 0,20×80 = 28 + 10,5 + 22,5 + 16 = 77,0` → LULUS
- Budi: `0,35×40 + 0,15×50 + 0,30×45 + 0,20×45 = 14 + 7,5 + 13,5 + 9 = 44,0` → TIDAK LULUS

### Penjelasan Singkat

- Bobot: 35% + 15% + 30% + 20% = 100%, sehingga NA tetap dalam skala 0–100.
- Persentase ditulis dalam bentuk desimal (`0.35`, bukan `35`) agar hasilnya tidak membengkak 100 kali.
- `lagi = sc.next()` hanya membaca satu kata dan meninggalkan enter, sehingga perlu `sc.nextLine()` sesudahnya agar `sc.nextLine()` untuk nama berikutnya tidak membaca baris kosong.
- `equalsIgnoreCase("y")` membuat jawaban `y` maupun `Y` dianggap lanjut. Selain itu (misalnya `t`), perulangan berhenti.

---

## Perbandingan Pemilihan Struktur Data

| Tugas | Struktur | Alasan |
|---|---|---|
| Tugas 1 | Array 1 dimensi | Hanya satu pelanggan, sehingga data berupa satu deret 5 nilai |
| Tugas 2 | Array 2 dimensi (+ array nama 1 dimensi) | Banyak pegawai × 5 hari, jadi data berbentuk tabel baris–kolom |
| Tugas 3 | Tanpa array, hanya variabel & counter | Jumlah data tidak diketahui di awal dan hasilnya langsung diproses per mahasiswa |

---

## Kesimpulan

1. **Array 1 dimensi** cocok untuk sekumpulan data sejenis yang berderet, seperti 5 hasil uji kecepatan pada Tugas 1. **Array 2 dimensi** cocok untuk data bentuk tabel (baris dan kolom), seperti jam kerja pegawai × hari pada Tugas 2. Satu baris dari array 2 dimensi (`jamKerja[i]`) bisa langsung dikirim ke function sebagai array 1 dimensi.
2. **Function** memisahkan logika program: `main` hanya mengatur alur input dan output, sedangkan perhitungan (`hitungRataRata`, `cariJamTerbanyak`, `hitungNilaiAkhir`) dan penentuan status (`tentukanStatus`, `tentukanStatusLembur`) ada di function masing-masing. Hasilnya program lebih rapi, mudah dibaca, dan function bisa dipakai ulang.
3. **Validasi input** dengan `do-while` menjamin data yang diproses selalu benar (jam 0–12, nilai 0–100) karena input dibaca dulu lalu dicek, dan diulang sampai valid.
4. **Kondisi batas** perlu diperhatikan: pembagian dengan nol pada Tugas 1 (semua uji gagal), total tepat 40 jam bukan lembur pada Tugas 2, dan NA tepat 50 bukan lulus pada Tugas 3.
5. Pada program dengan input campuran `nextInt()`/`nextDouble()`/`next()` dan `nextLine()`, sisa enter harus dibuang dengan `sc.nextLine()` agar input teks tidak terlewat.